package com.example.thuvien.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.models.BookDetail;

public class BookDetailActivity extends AppCompatActivity {

    private TextView tvMaSach;
    private TextView tvTuaSach;
    private TextView tvMoTa;
    private TextView tvNgonNgu;
    private TextView tvSoTrang;
    private TextView tvNhaXB;
    private TextView tvNamXB;
    private TextView tvTacGia;
    private TextView tvTrangThai;
    private TextView tvViTri;
    private TextView tvDonGia;
    private ImageView imgBook;
    private LibraryServiceFacade libraryFacade;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_book_detail);

        tvMaSach = findViewById(R.id.tvDetailMaSach);
        tvTuaSach = findViewById(R.id.tvDetailTuaSach);
        tvMoTa = findViewById(R.id.tvDetailMoTa);
        tvNgonNgu = findViewById(R.id.tvDetailNgonNgu);
        tvSoTrang = findViewById(R.id.tvDetailSoTrang);
        tvNhaXB = findViewById(R.id.tvDetailNhaXB);
        tvNamXB = findViewById(R.id.tvDetailNamXB);
        tvTacGia = findViewById(R.id.tvDetailTacGia);
        imgBook = findViewById(R.id.imgDetailBook);
        tvTrangThai = findViewById(R.id.tvDetailTrangThai);
        tvViTri = findViewById(R.id.tvDetailViTri);
        tvDonGia = findViewById(R.id.tvDetailDonGia);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        bindBookData();
    }

    private void bindBookData() {
        String maSach = getIntent().getStringExtra("MaSach");
        if (maSach == null || maSach.trim().isEmpty()) {
            Toast.makeText(this, "Khong tim thay ma sach", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        BookDetail book = libraryFacade.getBookDetail(maSach);
        if (book == null) {
            Toast.makeText(this, "Sach khong ton tai hoac da bi xoa", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvMaSach.setText("Ma sach: " + safeText(book.getMaSach()));
        tvTuaSach.setText("Tua sach: " + safeText(book.getTieuDe()));
        tvMoTa.setText("Mo ta: " + safeText(book.getMoTa()));
        tvNgonNgu.setText("Ngon ngu: " + safeText(book.getNgonNgu()));
        tvSoTrang.setText("So trang: " + book.getSoTrang());
        tvNhaXB.setText("Nha xuat ban: " + safeText(book.getNhaXuatBan()));
        tvNamXB.setText("Nam xuat ban: " + book.getNamXuatBan());
        tvTacGia.setText("Tac gia: " + safeText(book.getTacGia()));
        tvTrangThai.setText("Trang thai: " + safeText(book.getTrangThai()));
        tvViTri.setText("Vi tri: " + safeText(book.getViTri()));
        tvDonGia.setText("Don gia: " + book.getDonGia() + " VND");

        int resId = getResources().getIdentifier(book.getHinhAnh(), "drawable", getPackageName());
        imgBook.setImageResource(resId > 0 ? resId : R.drawable.ic_book_placeholder);
    }

    private String safeText(String value) {
        return value == null ? "" : value;
    }
}
