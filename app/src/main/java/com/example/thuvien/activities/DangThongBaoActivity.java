package com.example.thuvien.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DangThongBaoActivity extends AppCompatActivity {

    private EditText edtTieuDe;
    private EditText edtNoiDung;
    private Button btnLuu;
    private Button btnHuy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_dang_thong_bao);

        edtTieuDe = findViewById(R.id.edtTieuDe);
        edtNoiDung = findViewById(R.id.edtNoiDung);
        btnLuu = findViewById(R.id.btnLuu);
        btnHuy = findViewById(R.id.btnHuy);

        btnHuy.setOnClickListener(v -> finish());
        btnLuu.setOnClickListener(v -> saveThongBao());
    }

    private void saveThongBao() {
        String tieuDe = edtTieuDe.getText().toString().trim();
        String noiDung = edtNoiDung.getText().toString().trim();

        if (tieuDe.isEmpty() || noiDung.isEmpty()) {
            Toast.makeText(this, "Vui long nhap du thong tin", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tieuDe.length() > 120) {
            Toast.makeText(this, "Tieu de qua dai (toi da 120 ky tu)", Toast.LENGTH_SHORT).show();
            return;
        }

        String ngay = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());
        Intent resultIntent = new Intent();
        resultIntent.putExtra("tieude", tieuDe);
        resultIntent.putExtra("noidung", noiDung);
        resultIntent.putExtra("ngay", ngay);
        setResult(Activity.RESULT_OK, resultIntent);
        finish();
    }
}
