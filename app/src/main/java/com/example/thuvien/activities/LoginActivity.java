package com.example.thuvien.activities;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.database.LibraryDatabase;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername;
    private EditText edtPassword;
    private Button btnLogin;
    private LibraryDatabase dbHelper;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        dbHelper = new LibraryDatabase(this);
        db = dbHelper.getReadableDatabase();

        btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void attemptLogin() {
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui long nhap day du thong tin", Toast.LENGTH_SHORT).show();
            return;
        }

        if (loginAdmin(username, password)) {
            return;
        }

        if (loginStudent(username, password)) {
            finish();
            return;
        }

        Toast.makeText(this, "Sai thong tin dang nhap hoac tai khoan bi khoa", Toast.LENGTH_SHORT).show();
    }

    private boolean loginAdmin(String username, String password) {
        String query = "SELECT 1 FROM Admin WHERE TenDangNhap = ? AND MatKhau = ?";
        try (Cursor cursorAdmin = db.rawQuery(query, new String[]{username, password})) {
            if (!cursorAdmin.moveToFirst()) {
                return false;
            }
        }

        SessionManager.saveSession(this, SessionManager.ROLE_ADMIN, username);
        SessionManager.syncAuditSession(this, username);
        Toast.makeText(this, "Dang nhap thanh cong voi vai tro Admin", Toast.LENGTH_SHORT).show();
        finish();
        return true;
    }

    private boolean loginStudent(String username, String password) {
        String activeStatus = "Hoat dong";
        String query = "SELECT MaThe FROM TheThuVien " +
                "WHERE (HoTen = ? OR MSSV = ? OR MaThe = ?) " +
                "AND MSSV = ? AND TrangThai = ?";

        try (Cursor cursorSV = db.rawQuery(query, new String[]{username, username, username, password, activeStatus})) {
            if (!cursorSV.moveToFirst()) {
                return false;
            }

            String maThe = cursorSV.getString(cursorSV.getColumnIndexOrThrow("MaThe"));
            SessionManager.saveSession(this, SessionManager.ROLE_STUDENT, maThe);
            // Student actions should not be inserted into admin audit session.
            SessionManager.syncAuditSession(this, null);
            Toast.makeText(this, "Dang nhap thanh cong voi vai tro Sinh vien", Toast.LENGTH_SHORT).show();
            return true;
        }
    }

    @Override
    protected void onDestroy() {
        if (db != null && db.isOpen()) {
            db.close();
        }
        super.onDestroy();
    }
}
