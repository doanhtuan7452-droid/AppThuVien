package com.example.thuvien.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.adapters.TitleAdapter;
import com.example.thuvien.models.Title;

import java.util.ArrayList;
import java.util.List;

public class ManageTitleActivity extends AppCompatActivity {

    private EditText edtMa;
    private EditText edtTieuDe;
    private EditText edtNXB;
    private EditText edtNam;
    private EditText edtMoTa;
    private EditText edtNgonNgu;
    private EditText edtTrang;
    private EditText edtHinh;
    private Button btnLuu;
    private RecyclerView recycler;
    private final List<Title> titles = new ArrayList<>();
    private TitleAdapter adapter;
    private LibraryServiceFacade libraryFacade;
    private Title suaTua = null;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_manage_title);

        edtMa = findViewById(R.id.edtMaTua);
        edtTieuDe = findViewById(R.id.edtTieuDe);
        edtNXB = findViewById(R.id.edtNXB);
        edtNam = findViewById(R.id.edtNamXB);
        edtMoTa = findViewById(R.id.edtMoTa);
        edtNgonNgu = findViewById(R.id.edtNgonNgu);
        edtTrang = findViewById(R.id.edtSoTrang);
        edtHinh = findViewById(R.id.edtHinhAnh);
        btnLuu = findViewById(R.id.btnLuuTua);
        recycler = findViewById(R.id.recyclerTua);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        titles.addAll(libraryFacade.getAllTitles());

        adapter = new TitleAdapter(titles, new TitleAdapter.OnTitleClickListener() {
            @Override
            public void onEdit(Title t) {
                suaTua = t;
                edtMa.setText(t.getMaTua());
                edtMa.setEnabled(false);
                edtTieuDe.setText(t.getTieuDe());
                edtNXB.setText(t.getNhaXuatBan());
                edtNam.setText(String.valueOf(t.getNamXuatBan()));
                edtMoTa.setText(t.getMoTa());
                edtNgonNgu.setText(t.getNgonNgu());
                edtTrang.setText(String.valueOf(t.getSoTrang()));
                edtHinh.setText(t.getHinhAnh());
                btnLuu.setText("Cap nhat");
            }

            @Override
            public void onDelete(Title t) {
                boolean deleted = libraryFacade.deleteTitle(t.getMaTua());
                if (!deleted) {
                    Toast.makeText(ManageTitleActivity.this,
                            "Khong the xoa tua sach dang duoc gan cho sach",
                            Toast.LENGTH_LONG).show();
                    return;
                }
                Toast.makeText(ManageTitleActivity.this, "Da xoa tua sach", Toast.LENGTH_SHORT).show();
                reloadData();
            }
        });

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        btnLuu.setOnClickListener(v -> saveTitle());
    }

    private void saveTitle() {
        String ma = edtMa.getText().toString().trim();
        String tieuDe = edtTieuDe.getText().toString().trim();
        String nxb = edtNXB.getText().toString().trim();
        String namText = edtNam.getText().toString().trim();
        String moTa = edtMoTa.getText().toString().trim();
        String ngonNgu = edtNgonNgu.getText().toString().trim();
        String trangText = edtTrang.getText().toString().trim();
        String hinh = edtHinh.getText().toString().trim();

        if (ma.isEmpty() || tieuDe.isEmpty() || namText.isEmpty() || trangText.isEmpty()) {
            Toast.makeText(this, "Vui long nhap day du cac truong bat buoc", Toast.LENGTH_SHORT).show();
            return;
        }

        int nam;
        int trang;
        try {
            nam = Integer.parseInt(namText);
            trang = Integer.parseInt(trangText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nam xuat ban hoac so trang khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }

        if (nam < 0 || nam > 2100 || trang < 0) {
            Toast.makeText(this, "Nam xuat ban hoac so trang khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }

        Title t = new Title(ma, tieuDe, nxb, nam, moTa, ngonNgu, trang, hinh);
        boolean success;
        if (suaTua == null) {
            success = libraryFacade.addTitle(t);
        } else {
            success = libraryFacade.updateTitle(t);
        }

        if (!success) {
            Toast.makeText(this, "Luu tua sach that bai. Kiem tra ma tua trung lap", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "Da luu tua sach", Toast.LENGTH_SHORT).show();
        resetForm();
        reloadData();
    }

    private void reloadData() {
        titles.clear();
        titles.addAll(libraryFacade.getAllTitles());
        adapter.notifyDataSetChanged();
    }

    private void resetForm() {
        suaTua = null;
        edtMa.setEnabled(true);
        edtMa.setText("");
        edtTieuDe.setText("");
        edtNXB.setText("");
        edtNam.setText("");
        edtMoTa.setText("");
        edtNgonNgu.setText("");
        edtTrang.setText("");
        edtHinh.setText("");
        btnLuu.setText("Luu");
    }
}
