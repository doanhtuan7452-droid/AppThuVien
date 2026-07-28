package com.example.thuvien.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.adapters.XuPhatAdapter;
import com.example.thuvien.commands.XuPhatDeleteCommand;
import com.example.thuvien.commands.XuPhatSaveCommand;
import com.example.thuvien.commands.LibraryCommand;
import com.example.thuvien.models.XuPhat;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class XuPhatActivity extends AppCompatActivity {

    private EditText edtMaChiTiet;
    private EditText edtLyDo;
    private EditText edtSoTienPhat;
    private MaterialButton btnLuuXuPhat;
    private RecyclerView recyclerXuPhat;

    private LibraryServiceFacade libraryFacade;
    private XuPhatAdapter adapter;
    private final List<XuPhat> xuPhatList = new ArrayList<>();

    private int selectedMaPhat = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_xu_phat);

        anhXa();
        libraryFacade = LibraryServiceFacade.createDefault(this);
        recyclerXuPhat.setLayoutManager(new LinearLayoutManager(this));
        loadData();

        btnLuuXuPhat.setOnClickListener(view -> saveXuPhat());
    }

    private void anhXa() {
        edtMaChiTiet = findViewById(R.id.edtMaChiTiet);
        edtLyDo = findViewById(R.id.edtLyDo);
        edtSoTienPhat = findViewById(R.id.edtSoTienPhat);
        btnLuuXuPhat = findViewById(R.id.btnLuuXuPhat);
        recyclerXuPhat = findViewById(R.id.recyclerXuPhat);
    }

    private void loadData() {
        xuPhatList.clear();
        xuPhatList.addAll(libraryFacade.getAllXuPhat());
        adapter = new XuPhatAdapter(this, xuPhatList, this::showEditDeleteDialog);
        recyclerXuPhat.setAdapter(adapter);
    }

    private void saveXuPhat() {
        String maPhieu = edtMaChiTiet.getText().toString().trim();
        String lyDo = edtLyDo.getText().toString().trim();
        String soTienStr = edtSoTienPhat.getText().toString().trim();

        if (maPhieu.isEmpty() || lyDo.isEmpty() || soTienStr.isEmpty()) {
            Toast.makeText(this, "Vui long nhap day du thong tin", Toast.LENGTH_SHORT).show();
            return;
        }

        double soTien;
        try {
            soTien = Double.parseDouble(soTienStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "So tien khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }
        if (soTien <= 0) {
            Toast.makeText(this, "So tien khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }

        LibraryCommand command = new XuPhatSaveCommand(libraryFacade, selectedMaPhat, maPhieu, lyDo, soTien);
        boolean success = command.execute();

        if (selectedMaPhat == -1 && success) {
            Toast.makeText(this, "Da them xu phat", Toast.LENGTH_SHORT).show();
        }
        if (selectedMaPhat != -1 && success) {
            Toast.makeText(this, "Da cap nhat xu phat", Toast.LENGTH_SHORT).show();
        }

        if (!success) {
            Toast.makeText(this, "Luu xu phat that bai. Kiem tra ma phieu muon tra", Toast.LENGTH_LONG).show();
            return;
        }

        clearInput();
        loadData();
    }

    private void clearInput() {
        selectedMaPhat = -1;
        edtMaChiTiet.setEnabled(true);
        edtMaChiTiet.setText("");
        edtLyDo.setText("");
        edtSoTienPhat.setText("");
        btnLuuXuPhat.setText("Luu");
    }

    private void showEditDeleteDialog(XuPhat xuPhat) {
        new AlertDialog.Builder(this)
                .setTitle("Chon hanh dong")
                .setMessage("Ban muon sua hay xoa xu phat nay?")
                .setPositiveButton("Sua", (dialog, which) -> {
                    String maPhieu = libraryFacade.getMaPhieuByMaChiTiet(xuPhat.getMaChiTiet());
                    if (maPhieu == null || maPhieu.trim().isEmpty()) {
                        edtMaChiTiet.setText(String.valueOf(xuPhat.getMaChiTiet()));
                    } else {
                        edtMaChiTiet.setText(maPhieu);
                    }
                    edtMaChiTiet.setEnabled(false);
                    edtLyDo.setText(xuPhat.getLyDo());
                    edtSoTienPhat.setText(String.valueOf(xuPhat.getSoTienPhat()));
                    selectedMaPhat = xuPhat.getMaPhat();
                    btnLuuXuPhat.setText("Cap nhat");
                })
                .setNegativeButton("Xoa", (dialog, which) -> {
                    LibraryCommand command = new XuPhatDeleteCommand(libraryFacade, xuPhat.getMaPhat());
                    boolean deleted = command.execute();
                    if (deleted) {
                        Toast.makeText(this, "Da xoa xu phat", Toast.LENGTH_SHORT).show();
                        loadData();
                    } else {
                        Toast.makeText(this, "Xoa that bai", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNeutralButton("Huy", null)
                .show();
    }
}
