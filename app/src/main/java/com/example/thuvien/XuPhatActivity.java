package com.example.thuvien;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class XuPhatActivity extends AppCompatActivity {

    private EditText edtMaChiTiet, edtLyDo, edtSoTienPhat;
    private MaterialButton btnLuuXuPhat;
    private RecyclerView recyclerXuPhat;

    private XuPhatQueryDB xuPhatQueryDB;
    private XuPhatAdapter adapter;
    private List<XuPhat> xuPhatList;

    private int selectedMaPhat = -1; // -1: đang thêm mới, != -1: đang sửa

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xu_phat);

        anhXa();
        xuPhatQueryDB = new XuPhatQueryDB(this);
        loadData();

        btnLuuXuPhat.setOnClickListener(view -> {
            String maChiTietStr = edtMaChiTiet.getText().toString().trim();
            String lyDo = edtLyDo.getText().toString().trim();
            String soTienStr = edtSoTienPhat.getText().toString().trim();

            if (maChiTietStr.isEmpty() || lyDo.isEmpty() || soTienStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            int maChiTiet = Integer.parseInt(maChiTietStr);
            double soTien = Double.parseDouble(soTienStr);

            if (selectedMaPhat == -1) {
                xuPhatQueryDB.addXuPhat(maChiTiet, lyDo, soTien);
                Toast.makeText(this, "Đã thêm xử phạt", Toast.LENGTH_SHORT).show();
            } else {
                xuPhatQueryDB.updateXuPhat(selectedMaPhat, lyDo, soTien);
                Toast.makeText(this, "Đã cập nhật xử phạt", Toast.LENGTH_SHORT).show();
                selectedMaPhat = -1; // quay lại chế độ thêm
                btnLuuXuPhat.setText("Lưu");
            }

            clearInput();
            loadData();
        });
    }

    private void anhXa() {
        edtMaChiTiet = findViewById(R.id.edtMaChiTiet);
        edtLyDo = findViewById(R.id.edtLyDo);
        edtSoTienPhat = findViewById(R.id.edtSoTienPhat);
        btnLuuXuPhat = findViewById(R.id.btnLuuXuPhat);
        recyclerXuPhat = findViewById(R.id.recyclerXuPhat);
    }

    private void loadData() {
        xuPhatList = xuPhatQueryDB.getAllXuPhat();
        adapter = new XuPhatAdapter(this, xuPhatList, this::showEditDeleteDialog);
        recyclerXuPhat.setLayoutManager(new LinearLayoutManager(this));
        recyclerXuPhat.setAdapter(adapter);
    }

    private void clearInput() {
        edtMaChiTiet.setText("");
        edtLyDo.setText("");
        edtSoTienPhat.setText("");
        btnLuuXuPhat.setText("Lưu");
    }

    private void showEditDeleteDialog(XuPhat xuPhat) {
        new AlertDialog.Builder(this)
                .setTitle("Chọn hành động")
                .setMessage("Bạn muốn sửa hay xóa xử phạt này?")
                .setPositiveButton("Sửa", (dialog, which) -> {
                    edtMaChiTiet.setText(String.valueOf(xuPhat.getMaChiTiet()));
                    edtLyDo.setText(xuPhat.getLyDo());
                    edtSoTienPhat.setText(String.valueOf(xuPhat.getSoTienPhat()));
                    selectedMaPhat = xuPhat.getMaPhat();
                    btnLuuXuPhat.setText("Cập nhật");
                })
                .setNegativeButton("Xóa", (dialog, which) -> {
                    xuPhatQueryDB.deleteXuPhat(xuPhat.getMaPhat());
                    Toast.makeText(this, "Đã xóa xử phạt", Toast.LENGTH_SHORT).show();
                    loadData();
                })
                .setNeutralButton("Hủy", null)
                .show();
    }
}
