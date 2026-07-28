package com.example.thuvien.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.AdminAdapter;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.Admin;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class AdminActivity extends AppCompatActivity {

    private EditText edtTenDangNhap;
    private EditText edtMatKhau;
    private EditText edtHoTen;
    private EditText edtVaiTro;
    private MaterialButton btnLuu;
    private RecyclerView recyclerAdmin;

    private LibraryServiceFacade libraryFacade;
    private AdminAdapter adapter;
    private final List<Admin> adminList = new ArrayList<>();
    private Admin adminDangSua = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_admin);

        edtTenDangNhap = findViewById(R.id.edtTenDangNhap);
        edtMatKhau = findViewById(R.id.edtMatKhau);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtVaiTro = findViewById(R.id.edtVaiTro);
        btnLuu = findViewById(R.id.btnLuuAdmin);
        recyclerAdmin = findViewById(R.id.recyclerAdmin);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        setupRecycler();
        loadAdmins();

        btnLuu.setOnClickListener(v -> saveAdmin());
    }

    private void saveAdmin() {
        String username = edtTenDangNhap.getText().toString().trim();
        String password = edtMatKhau.getText().toString().trim();
        String fullName = edtHoTen.getText().toString().trim();
        String role = edtVaiTro.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui long nhap ten dang nhap va mat khau", Toast.LENGTH_SHORT).show();
            return;
        }
        if (role.isEmpty()) {
            role = "ThuThu";
        }

        boolean success;
        if (adminDangSua == null) {
            Admin admin = new Admin(username, password, fullName, role);
            success = libraryFacade.addAdmin(admin);
            if (success) {
                Toast.makeText(this, "Da them tai khoan", Toast.LENGTH_SHORT).show();
            }
        } else {
            adminDangSua.setMatKhau(password);
            adminDangSua.setHoTen(fullName);
            adminDangSua.setVaiTro(role);
            success = libraryFacade.updateAdmin(adminDangSua);
            if (success) {
                Toast.makeText(this, "Da cap nhat tai khoan", Toast.LENGTH_SHORT).show();
            }
        }

        if (!success) {
            Toast.makeText(this, "Luu tai khoan that bai. Kiem tra trung du lieu", Toast.LENGTH_LONG).show();
            return;
        }

        clearForm();
        loadAdmins();
    }

    private void setupRecycler() {
        adapter = new AdminAdapter(adminList, new AdminAdapter.OnAdminClickListener() {
            @Override
            public void onEdit(Admin admin) {
                Admin editableAdmin = admin.copy();
                edtTenDangNhap.setText(editableAdmin.getTenDangNhap());
                edtTenDangNhap.setEnabled(false);
                edtMatKhau.setText(editableAdmin.getMatKhau());
                edtHoTen.setText(editableAdmin.getHoTen());
                edtVaiTro.setText(editableAdmin.getVaiTro());
                adminDangSua = editableAdmin;
                btnLuu.setText("Cap nhat");
            }

            @Override
            public void onDelete(Admin admin) {
                String currentUser = SessionManager.getUser(AdminActivity.this);
                if (admin.getTenDangNhap().equals(currentUser)) {
                    Toast.makeText(AdminActivity.this, "Khong the xoa tai khoan dang dang nhap", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean deleted = libraryFacade.deleteAdmin(admin.getTenDangNhap());
                if (!deleted) {
                    Toast.makeText(AdminActivity.this,
                            "Khong the xoa tai khoan nay (co the la tai khoan he thong)",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                Toast.makeText(AdminActivity.this, "Da xoa " + admin.getTenDangNhap(), Toast.LENGTH_SHORT).show();
                loadAdmins();
            }
        });

        recyclerAdmin.setLayoutManager(new LinearLayoutManager(this));
        recyclerAdmin.setAdapter(adapter);
    }

    private void loadAdmins() {
        adminList.clear();
        adminList.addAll(libraryFacade.getAllAdmins());
        adapter.notifyDataSetChanged();
    }

    private void clearForm() {
        adminDangSua = null;
        edtTenDangNhap.setText("");
        edtTenDangNhap.setEnabled(true);
        edtMatKhau.setText("");
        edtHoTen.setText("");
        edtVaiTro.setText("");
        btnLuu.setText("Luu");
    }
}
