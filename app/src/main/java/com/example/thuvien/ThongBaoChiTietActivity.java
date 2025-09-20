package com.example.thuvien;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ThongBaoChiTietActivity extends AppCompatActivity {

    TextView txtTieuDe, txtNoiDung, txtNgay;
    ImageView imgThongBao;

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
        btnXoa.setOnClickListener(v -> {
            new AlertDialog.Builder(ThongBaoChiTietActivity.this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc muốn xóa thông báo này không?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        // Trả kết quả về Fragment để xóa
                        Intent resultIntent = new Intent();
                        resultIntent.putExtra("delete", true);
                        resultIntent.putExtra("tieude", ThongBao.getTieuDe()); // truyền tiêu đề hoặc id
                        setResult(RESULT_OK, resultIntent);
                        finish();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });


        Intent intent = getIntent();
        if (intent != null) {
            String tieuDe = intent.getStringExtra("tieude");
            String noidung = intent.getStringExtra("noidung");
            String ngay = intent.getStringExtra("ngay");

            txtTieuDe.setText(tieuDe);
            txtNoiDung.setText(noidung);
            txtNgay.setText(ngay);

            imgThongBao.setImageResource(R.drawable.img_thongbao); // ảnh bạn thêm vào drawable
        }
    }
}
