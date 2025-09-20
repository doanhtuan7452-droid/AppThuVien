package com.example.thuvien;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword;
    private Button btnLogin;
    private LibraryDatabase dbHelper;
    private SQLiteDatabase db;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // Tên layout chứa LinearLayout bạn gửi

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        dbHelper = new LibraryDatabase(this);
        db = dbHelper.getReadableDatabase();

        sharedPreferences = getSharedPreferences("LoginPrefs", MODE_PRIVATE);

        btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void attemptLogin() {
        String username = edtUsername.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Kiểm tra Admin
        Cursor cursorAdmin = db.rawQuery("SELECT * FROM Admin WHERE TenDangNhap = ? AND MatKhau = ?", new String[]{username, password});
        if (cursorAdmin.moveToFirst()) {
            saveSession("admin", username);
            Toast.makeText(this, "Đăng nhập thành công với vai trò Admin", Toast.LENGTH_SHORT).show();
            SQLiteDatabase writableDb = dbHelper.getWritableDatabase();
            writableDb.execSQL("DELETE FROM Session"); // Xóa phiên cũ
            writableDb.execSQL("INSERT INTO Session (TenDangNhap) VALUES (?)", new Object[]{username});
            finish();
            return;
        }

        // 2. Kiểm tra Sinh viên
        Cursor cursorSV = db.rawQuery("SELECT * FROM TheThuVien WHERE HoTen = ? AND MSSV = ? AND TrangThai = 'Hoạt động'", new String[]{username, password});
        if (cursorSV.moveToFirst()) {
            saveSession("student", cursorSV.getString(cursorSV.getColumnIndexOrThrow("MaThe")));
            Toast.makeText(this, "Đăng nhập thành công với vai trò Sinh viên", Toast.LENGTH_SHORT).show();
            String simulatedUsername = "sinhvien_" + password; // password là MSSV
            SQLiteDatabase writableDb = dbHelper.getWritableDatabase();
            writableDb.execSQL("DELETE FROM Session");
            writableDb.execSQL("INSERT INTO Session (TenDangNhap) VALUES (?)", new Object[]{simulatedUsername});
            finish();
            return;
        }

        Toast.makeText(this, "Sai thông tin đăng nhập hoặc tài khoản bị khóa", Toast.LENGTH_SHORT).show();
    }

    private void saveSession(String role, String identifier) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("role", role);
        editor.putString("user", identifier);
        editor.apply();
    }
}
