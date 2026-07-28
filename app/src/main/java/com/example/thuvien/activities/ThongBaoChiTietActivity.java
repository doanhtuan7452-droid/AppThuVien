package com.example.thuvien.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;

public class ThongBaoChiTietActivity extends AppCompatActivity {

    private TextView txtTieuDe;
    private TextView txtNoiDung;
    private TextView txtNgay;
    private ImageView imgThongBao;
    private String thongBaoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_bao_chi_tiet);

        txtTieuDe = findViewById(R.id.txtTieuDeChiTiet);
        txtNoiDung = findViewById(R.id.txtNoiDungChiTiet);
        txtNgay = findViewById(R.id.txtNgayChiTiet);
        imgThongBao = findViewById(R.id.imgThongBaoChiTiet);

        ImageView btnBack = findViewById(R.id.btnBackThongBao);
        btnBack.setOnClickListener(v -> finish());

        ImageView btnXoa = findViewById(R.id.btnXoaThongBao);
        boolean canDelete = getIntent().getBooleanExtra("can_delete", SessionManager.isAdmin(this));
        btnXoa.setVisibility(canDelete ? View.VISIBLE : View.GONE);
        if (canDelete) {
            btnXoa.setOnClickListener(v -> showDeleteDialog());
        }

        bindIntentData(getIntent());
    }

    private void bindIntentData(Intent intent) {
        if (intent == null) {
            finish();
            return;
        }

        thongBaoId = intent.getStringExtra("id");
        String tieuDe = safeText(intent.getStringExtra("tieude"));
        String noiDung = safeText(intent.getStringExtra("noidung"));
        String ngay = safeText(intent.getStringExtra("ngay"));

        txtTieuDe.setText(tieuDe);
        txtNoiDung.setText(noiDung);
        txtNgay.setText(ngay);
        imgThongBao.setImageResource(R.drawable.img_thongbao);
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Xac nhan xoa")
                .setMessage("Ban co chac muon xoa thong bao nay khong?")
                .setPositiveButton("Xoa", (dialog, which) -> {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("delete", true);
                    resultIntent.putExtra("id", thongBaoId);
                    setResult(RESULT_OK, resultIntent);
                    finish();
                })
                .setNegativeButton("Huy", null)
                .show();
    }

    private String safeText(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "";
        }
        return value.trim();
    }
}
