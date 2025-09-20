package com.example.thuvien;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class AdminActivity extends AppCompatActivity {

    private EditText edtTenDangNhap, edtMatKhau, edtHoTen, edtVaiTro;
    private MaterialButton btnLuu;
    private RecyclerView recyclerAdmin;

    private AccountQueryDB accountQueryDB;
    private AdminAdapter adapter;
    private List<Admin> adminList;
    private Admin adminDangSua = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        // Ánh xạ
        edtTenDangNhap = findViewById(R.id.edtTenDangNhap);
        edtMatKhau = findViewById(R.id.edtMatKhau);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtVaiTro = findViewById(R.id.edtVaiTro);
        btnLuu = findViewById(R.id.btnLuuAdmin);
        recyclerAdmin = findViewById(R.id.recyclerAdmin);

        accountQueryDB = new AccountQueryDB(this);
        loadAdmins();

        btnLuu.setOnClickListener(v -> {
            String username = edtTenDangNhap.getText().toString().trim();
            String password = edtMatKhau.getText().toString().trim();
            String fullName = edtHoTen.getText().toString().trim();
            String role = edtVaiTro.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên đăng nhập và mật khẩu", Toast.LENGTH_SHORT).show();
                return;
            }

            if (adminDangSua == null) {
                // Thêm mới
                Admin admin = new Admin(username, password, fullName, role);
                accountQueryDB.addAdmin(admin);
                Toast.makeText(this, "Đã thêm tài khoản", Toast.LENGTH_SHORT).show();
            } else {
                // Cập nhật
                adminDangSua.setMatKhau(password);
                adminDangSua.setHoTen(fullName);
                adminDangSua.setVaiTro(role);
                accountQueryDB.updateAdmin(adminDangSua);
                Toast.makeText(this, "Đã cập nhật tài khoản", Toast.LENGTH_SHORT).show();
                adminDangSua = null;
            }

            clearForm();
            loadAdmins();
        });
    }

    private void loadAdmins() {
        adminList = accountQueryDB.getAllAdmins();
        adapter = new AdminAdapter(adminList, new AdminAdapter.OnAdminClickListener() {
            @Override
            public void onEdit(Admin admin) {
                edtTenDangNhap.setText(admin.getTenDangNhap());
                edtTenDangNhap.setEnabled(false);
                edtMatKhau.setText(admin.getMatKhau());
                edtHoTen.setText(admin.getHoTen());
                edtVaiTro.setText(admin.getVaiTro());
                adminDangSua = admin;
            }

            @Override
            public void onDelete(Admin admin) {
                accountQueryDB.deleteAdmin(admin.getTenDangNhap());
                Toast.makeText(AdminActivity.this, "Đã xóa " + admin.getTenDangNhap(), Toast.LENGTH_SHORT).show();
                loadAdmins();
            }
        });

        recyclerAdmin.setLayoutManager(new LinearLayoutManager(this));
        recyclerAdmin.setAdapter(adapter);
    }

    private void clearForm() {
        edtTenDangNhap.setText("");
        edtTenDangNhap.setEnabled(true);
        edtMatKhau.setText("");
        edtHoTen.setText("");
        edtVaiTro.setText("");
    }
}