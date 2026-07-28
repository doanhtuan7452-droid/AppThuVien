package com.example.thuvien.activities;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.adapters.MuonTraAdapter;
import com.example.thuvien.commands.MuonTraDeleteCommand;
import com.example.thuvien.commands.MuonTraSaveCommand;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.commands.LibraryCommand;
import com.example.thuvien.models.MuonTra;
import com.example.thuvien.models.MuonTraFull;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MuonTraActivity extends AppCompatActivity {

    private EditText edtMaPhieu;
    private EditText edtMaThe;
    private EditText edtHanTra;
    private EditText edtMaSach;
    private EditText edtNgayTra;
    private EditText edtSoTienCoc;
    private CheckBox checkboxDaHoanTien;
    private MaterialButton btnLuuMuonTra;
    private RecyclerView recyclerView;

    private MuonTraAdapter adapter;
    private final List<MuonTraFull> muonTraList = new ArrayList<>();
    private LibraryServiceFacade libraryFacade;

    private boolean isEditing = false;
    private String ngayMuonDangSua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_muon_tra);

        edtMaPhieu = findViewById(R.id.edtMaPhieu);
        edtMaThe = findViewById(R.id.edtMaThe);
        edtHanTra = findViewById(R.id.edtHanTra);
        edtMaSach = findViewById(R.id.edtMaSach);
        edtNgayTra = findViewById(R.id.edtNgayTra);
        edtSoTienCoc = findViewById(R.id.edtSoTienCoc);
        checkboxDaHoanTien = findViewById(R.id.checkboxDaHoanTien);
        btnLuuMuonTra = findViewById(R.id.btnLuuMuonTra);
        recyclerView = findViewById(R.id.recyclerMuonTra);

        libraryFacade = LibraryServiceFacade.createDefault(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setNestedScrollingEnabled(false);
        loadData();

        btnLuuMuonTra.setOnClickListener(v -> saveMuonTra());
    }

    private void saveMuonTra() {
        String maPhieu = edtMaPhieu.getText().toString().trim();
        String maThe = edtMaThe.getText().toString().trim();
        String hanTra = edtHanTra.getText().toString().trim();
        String maSach = edtMaSach.getText().toString().trim();
        String ngayTra = edtNgayTra.getText().toString().trim();
        String strTienCoc = edtSoTienCoc.getText().toString().trim();

        if (maPhieu.isEmpty() || maThe.isEmpty() || hanTra.isEmpty() || maSach.isEmpty()) {
            Toast.makeText(this, "Vui long nhap day du thong tin bat buoc", Toast.LENGTH_SHORT).show();
            return;
        }

        double soTienCoc;
        try {
            soTienCoc = strTienCoc.isEmpty() ? 0 : Double.parseDouble(strTienCoc);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "So tien coc khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }
        if (soTienCoc < 0) {
            Toast.makeText(this, "So tien coc khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }

        int daHoanTien = checkboxDaHoanTien.isChecked() ? 1 : 0;
        String ngayMuon = isEditing && ngayMuonDangSua != null
                ? ngayMuonDangSua
                : new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        MuonTra muonTra = new MuonTra(maPhieu, maThe, ngayMuon, hanTra);

        LibraryCommand command = new MuonTraSaveCommand(
                libraryFacade,
                isEditing,
                muonTra,
                maSach,
                ngayTra,
                soTienCoc,
                daHoanTien
        );

        boolean success = command.execute();

        if (isEditing && success) {
            Toast.makeText(this, "Cap nhat thanh cong", Toast.LENGTH_SHORT).show();
        }
        if (!isEditing && success) {
            Toast.makeText(this, "Luu muon tra thanh cong", Toast.LENGTH_SHORT).show();
        }

        if (!success) {
            Toast.makeText(this, "Luu that bai. Kiem tra ma the, ma sach va ngay", Toast.LENGTH_LONG).show();
            return;
        }

        clearFields();
        loadData();
    }

    private void loadData() {
        muonTraList.clear();
        muonTraList.addAll(libraryFacade.getAllMuonTraFull());

        adapter = new MuonTraAdapter(this, muonTraList, this::showActionDialog);
        recyclerView.setAdapter(adapter);
    }

    private void showActionDialog(MuonTraFull item) {
        new AlertDialog.Builder(this)
                .setTitle("Chon thao tac")
                .setMessage("Ban muon sua hay xoa phieu muon nay?")
                .setPositiveButton("Sua", (dialog, which) -> bindItemToForm(item))
                .setNegativeButton("Xoa", (dialog, which) -> {
                    LibraryCommand deleteCommand = new MuonTraDeleteCommand(libraryFacade, item.maPhieu);
                    boolean deleted = deleteCommand.execute();
                    if (deleted) {
                        Toast.makeText(this, "Da xoa", Toast.LENGTH_SHORT).show();
                        clearFields();
                        loadData();
                    } else {
                        Toast.makeText(this, "Xoa that bai", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNeutralButton("Huy", null)
                .show();
    }

    private void bindItemToForm(MuonTraFull item) {
        edtMaPhieu.setText(item.maPhieu);
        edtMaPhieu.setEnabled(false);
        edtMaThe.setText(item.maThe);
        edtHanTra.setText(item.hanTra);
        edtMaSach.setText(item.maSach);
        edtNgayTra.setText(item.ngayTra != null ? item.ngayTra : "");
        edtSoTienCoc.setText(String.valueOf(item.soTienCoc));
        checkboxDaHoanTien.setChecked(item.daHoanTien == 1);

        isEditing = true;
        ngayMuonDangSua = item.ngayMuon;
        btnLuuMuonTra.setText("Cap nhat muon tra");
    }

    private void clearFields() {
        edtMaPhieu.setText("");
        edtMaPhieu.setEnabled(true);
        edtMaThe.setText("");
        edtHanTra.setText("");
        edtMaSach.setText("");
        edtNgayTra.setText("");
        edtSoTienCoc.setText("");
        checkboxDaHoanTien.setChecked(false);
        isEditing = false;
        ngayMuonDangSua = null;
        btnLuuMuonTra.setText("Luu Muon Tra");
    }
}
