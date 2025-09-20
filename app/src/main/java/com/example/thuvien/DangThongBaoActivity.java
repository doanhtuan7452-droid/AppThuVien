package com.example.thuvien;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DangThongBaoActivity extends AppCompatActivity {

    EditText edtTieuDe, edtNoiDung;
    Button btnLuu, btnHuy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_thong_bao);

        edtTieuDe = findViewById(R.id.edtTieuDe);
        edtNoiDung = findViewById(R.id.edtNoiDung);
        btnLuu = findViewById(R.id.btnLuu);
        btnHuy = findViewById(R.id.btnHuy);

        btnHuy.setOnClickListener(v -> finish());

        btnLuu.setOnClickListener(v -> {
            String tieuDe = edtTieuDe.getText().toString().trim();
            String noiDung = edtNoiDung.getText().toString().trim();
            if (tieuDe.isEmpty() || noiDung.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            String ngay = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(new Date());

            Intent resultIntent = new Intent();
            resultIntent.putExtra("tieude", tieuDe);
            resultIntent.putExtra("noidung", noiDung);
            resultIntent.putExtra("ngay", ngay);
            setResult(Activity.RESULT_OK, resultIntent);
            finish();
        });
    }
}
