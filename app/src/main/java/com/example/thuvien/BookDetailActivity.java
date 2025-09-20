package com.example.thuvien;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.BookDetail;
import com.example.thuvien.MyQueryDB;
import com.example.thuvien.R;

public class BookDetailActivity extends AppCompatActivity {

    TextView tvMaSach, tvTuaSach, tvMoTa, tvNgonNgu, tvSoTrang, tvNhaXB, tvNamXB, tvTacGia, tvTrangThai, tvViTri, tvDonGia;
    ImageView imgBook;
    MyQueryDB db;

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

        db = new MyQueryDB(this);

        String maSach = getIntent().getStringExtra("MaSach");
        if (maSach != null) {
            BookDetail book = db.getBookDetail(maSach);
            if (book != null) {
                tvMaSach.setText("Mã sách: " + book.getMaSach());
                tvTuaSach.setText("Tựa sách: " + book.getTieuDe());
                tvMoTa.setText("Mô tả: " + book.getMoTa());
                tvNgonNgu.setText("Ngôn ngữ: " + book.getNgonNgu());
                tvSoTrang.setText("Số trang: " + book.getSoTrang());
                tvNhaXB.setText("Nhà xuất bản: " + book.getNhaXuatBan());
                tvNamXB.setText("Năm xuất bản: " + book.getNamXuatBan());
                tvTacGia.setText("Tác giả: " + book.getTacGia());
                tvTrangThai.setText("Trạng thái: " + book.getTrangThai());
                tvViTri.setText("Vị trí: " + book.getViTri());
                tvDonGia.setText("Đơn giá: " + book.getDonGia() + " VNĐ");

                int resId = getResources().getIdentifier(book.getHinhAnh(), "drawable", getPackageName());
                imgBook.setImageResource(resId > 0 ? resId : R.drawable.ic_launcher_background);
            }
        }
    }
}
