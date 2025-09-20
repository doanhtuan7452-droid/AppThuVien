package com.example.thuvien;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MuonTraActivity extends AppCompatActivity {

    EditText edtMaPhieu, edtMaThe, edtHanTra, edtMaSach, edtNgayTra, edtSoTienCoc;
    CheckBox checkboxDaHoanTien;
    MaterialButton btnLuuMuonTra;
    RecyclerView recyclerView;

    MuonTraAdapter adapter;
    List<MuonTraFull> muonTraList;
    MuonTraQueryDB db;

    boolean isEditing = false;
    String maPhieuDangSua = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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

        db = new MuonTraQueryDB(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setNestedScrollingEnabled(false);
        loadData();

        btnLuuMuonTra.setOnClickListener(v -> {
            String maPhieu = edtMaPhieu.getText().toString().trim();
            String maThe = edtMaThe.getText().toString().trim();
            String hanTra = edtHanTra.getText().toString().trim();
            String ngayMuon = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            String maSach = edtMaSach.getText().toString().trim();
            String ngayTra = edtNgayTra.getText().toString().trim();
            String strTienCoc = edtSoTienCoc.getText().toString().trim();
            double soTienCoc = strTienCoc.isEmpty() ? 0 : Double.parseDouble(strTienCoc);
            int daHoanTien = checkboxDaHoanTien.isChecked() ? 1 : 0;

            if (maPhieu.isEmpty() || maThe.isEmpty() || hanTra.isEmpty() || maSach.isEmpty()) {
                Toast.makeText(MuonTraActivity.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

            MuonTra muonTra = new MuonTra(maPhieu, maThe, ngayMuon, hanTra);

            if (isEditing) {
                boolean u1 = db.updateMuonTra(muonTra);
                boolean u2 = db.updateChiTiet(maPhieu, maSach, ngayTra);
                int maChiTiet = db.getMaChiTietByMaPhieu(maPhieu);
                boolean u3 = db.updateTienCoc(maChiTiet, soTienCoc, daHoanTien);

                if (u1 && u2 && u3) {
                    Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
                    isEditing = false;
                    maPhieuDangSua = "";
                } else {
                    Toast.makeText(this, "Cập nhật thất bại!", Toast.LENGTH_SHORT).show();
                }
            } else {
                db.insertMuonTra(muonTra, maSach, ngayTra, soTienCoc, daHoanTien);
                Toast.makeText(this, "Lưu mượn trả thành công!", Toast.LENGTH_SHORT).show();
            }

            clearFields();
            loadData();
        });
    }

    private void loadData() {
        muonTraList = db.getAllMuonTraFull();
        adapter = new MuonTraAdapter(this, muonTraList, item -> {
            // Gán dữ liệu vào form để sửa hoặc xóa
            edtMaPhieu.setText(item.maPhieu);
            edtMaThe.setText(item.maThe);
            edtHanTra.setText(item.hanTra);
            edtMaSach.setText(item.maSach);
            edtNgayTra.setText(item.ngayTra != null ? item.ngayTra : "");
            edtSoTienCoc.setText(String.valueOf(item.soTienCoc));
            checkboxDaHoanTien.setChecked(item.daHoanTien == 1);

            isEditing = true;
            maPhieuDangSua = item.maPhieu;

            // Hỏi người dùng muốn sửa hay xóa
            new AlertDialog.Builder(this)
                    .setTitle("Chọn thao tác")
                    .setMessage("Bạn muốn sửa hay xóa phiếu mượn này?")
                    .setPositiveButton("Sửa", (dialog, which) -> {
                        // đã nạp sẵn dữ liệu vào form rồi
                    })
                    .setNegativeButton("Xóa", (dialog, which) -> {
                        boolean deleted = db.deleteMuonTra(item.maPhieu);
                        if (deleted) {
                            Toast.makeText(this, "Đã xóa!", Toast.LENGTH_SHORT).show();
                            clearFields();
                            loadData();
                        } else {
                            Toast.makeText(this, "Xóa thất bại!", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNeutralButton("Hủy", null)
                    .show();
        });
        recyclerView.setAdapter(adapter);
    }

    private void clearFields() {
        edtMaPhieu.setText("");
        edtMaThe.setText("");
        edtHanTra.setText("");
        edtMaSach.setText("");
        edtNgayTra.setText("");
        edtSoTienCoc.setText("");
        checkboxDaHoanTien.setChecked(false);
        isEditing = false;
        maPhieuDangSua = "";
    }
}


