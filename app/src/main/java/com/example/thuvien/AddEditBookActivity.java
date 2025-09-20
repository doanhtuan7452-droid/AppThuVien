package com.example.thuvien;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.R;
import com.example.thuvien.LibraryDatabase;
import com.example.thuvien.Book;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.*;

public class AddEditBookActivity extends AppCompatActivity {

    EditText edtMaSach, edtViTri, edtGhiChu, edtDonGia;
    Spinner spinnerTuaSach;
    Button btnChonTacGia, btnLuu;
    TextView tvTacGiaDuocChon;

    String maSachSua = null; // nếu != null thì đang sửa
    String selectedMaTua;
    //String selectedMaTacGia;
    List<String> selectedMaTacGia = new ArrayList<>();
    List<String> listMaTua = new ArrayList<>();
    Map<String, String> mapMaTuaTieuDe = new HashMap<>();
    LibraryDatabase dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_book);

        edtMaSach = findViewById(R.id.edtMaSach);
        edtViTri = findViewById(R.id.edtViTri);
        edtGhiChu = findViewById(R.id.edtGhiChu);
        edtDonGia = findViewById(R.id.edtDonGia);
        spinnerTuaSach = findViewById(R.id.spinnerTuaSach);
        btnChonTacGia = findViewById(R.id.btnChonTacGia);
        tvTacGiaDuocChon = findViewById(R.id.tvTacGiaDuocChon);
        btnLuu = findViewById(R.id.btnLuu);

        dbHelper = new LibraryDatabase(this);

        loadTuaSachToSpinner();

        btnChonTacGia.setOnClickListener(v -> showTacGiaDialog());

        btnLuu.setOnClickListener(v -> saveBook());

        // Nhận dữ liệu sửa nếu có
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("book")) {
            Book book = (Book) intent.getSerializableExtra("book");
            maSachSua = book.getMaSach(); // 👉 Gán đúng vị trí trước khi dùng bên dưới

            edtMaSach.setText(book.getMaSach());
            edtMaSach.setEnabled(false); // Không cho sửa mã sách
            edtViTri.setText(book.getViTri());
            edtGhiChu.setText(book.getGhiChu());
            edtDonGia.setText(String.valueOf(book.getDonGia()));
            spinnerTuaSach.setSelection(listMaTua.indexOf(book.getMaTua()));

            // 👉 Load lại danh sách tác giả đã gắn với sách
            MyQueryDB myQueryDB = new MyQueryDB(this);
            selectedMaTacGia = myQueryDB.getAuthorsByBook(maSachSua); // Lấy list<String> MaTacGia

            // 👉 Lấy tên tác giả để hiển thị
            List<String> tenTacGiaList = new ArrayList<>();
            SQLiteDatabase db = dbHelper.getReadableDatabase();
            for (String maTacGia : selectedMaTacGia) {
                Cursor c = db.rawQuery("SELECT TenTacGia FROM TacGia WHERE MaTacGia=?", new String[]{maTacGia});
                if (c.moveToFirst()) {
                    tenTacGiaList.add(c.getString(0));
                }
                c.close();
            }
            db.close();

            tvTacGiaDuocChon.setText("Tác giả: " + String.join(", ", tenTacGiaList));
        }
    }

        private void loadTuaSachToSpinner() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT MaTua, TieuDe FROM TuaSach", null);
        List<String> titles = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {
                String maTua = cursor.getString(0);
                String title = cursor.getString(1);
                listMaTua.add(maTua);
                mapMaTuaTieuDe.put(title, maTua);
                titles.add(title);
            } while (cursor.moveToNext());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, titles);
        spinnerTuaSach.setAdapter(adapter);

        spinnerTuaSach.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String title = parent.getItemAtPosition(position).toString();
                selectedMaTua = mapMaTuaTieuDe.get(title);
            }

            public void onNothingSelected(AdapterView<?> parent) {}
        });

        cursor.close();
        db.close();
    }

    private void showTacGiaDialog() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT MaTacGia, TenTacGia FROM TacGia", null);

        List<String> tenTacGias = new ArrayList<>();
        List<String> maTacGias = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {
                maTacGias.add(cursor.getString(0));
                tenTacGias.add(cursor.getString(1));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        boolean[] checkedItems = new boolean[maTacGias.size()];
        for (int i = 0; i < maTacGias.size(); i++) {
            if (selectedMaTacGia.contains(maTacGias.get(i))) {
                checkedItems[i] = true;
            }
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Chọn tác giả");

        builder.setMultiChoiceItems(tenTacGias.toArray(new String[0]), checkedItems,
                (dialog, which, isChecked) -> {
                    String ma = maTacGias.get(which);

                    if (isChecked) {
                        if (!selectedMaTacGia.contains(ma)) {
                            selectedMaTacGia.add(ma);
                        }
                    } else {
                        selectedMaTacGia.remove(ma);
                    }
                });

        builder.setPositiveButton("OK", (dialog, which) -> {
            // ✅ Cập nhật lại hiển thị tên tác giả sau khi chọn
            List<String> tenTacGiaDaChon = new ArrayList<>();
            for (String maTacGia : selectedMaTacGia) {
                int index = maTacGias.indexOf(maTacGia);
                if (index >= 0) {
                    tenTacGiaDaChon.add(tenTacGias.get(index));
                }
            }
            tvTacGiaDuocChon.setText("Tác giả: " + String.join(", ", tenTacGiaDaChon));
        });

        builder.setNegativeButton("Hủy", null);
        builder.create().show();
    }


    private void saveBook() {
        String maSach = edtMaSach.getText().toString().trim();
        String viTri = edtViTri.getText().toString().trim();
        String ghiChu = edtGhiChu.getText().toString().trim();
        String donGiaStr = edtDonGia.getText().toString().trim();

        if (maSach.isEmpty() || selectedMaTua == null || selectedMaTacGia == null || donGiaStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng điền đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        double donGia = Double.parseDouble(donGiaStr);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        if (maSachSua == null) {
            // Thêm mới
            db.execSQL("INSERT INTO Sach (MaSach, MaTua, TrangThai, ViTri, GhiChu, DonGia) VALUES (?, ?, 'Có sẵn', ?, ?, ?)",
                    new Object[]{maSach, selectedMaTua, viTri, ghiChu, donGia});

            db.execSQL("INSERT OR IGNORE INTO TuaSach_TacGia (MaTua, MaTacGia) VALUES (?, ?)", new Object[]{selectedMaTua, selectedMaTacGia});
        } else {
            // Sửa sách
            db.execSQL("UPDATE Sach SET MaTua=?, ViTri=?, GhiChu=?, DonGia=? WHERE MaSach=?",
                    new Object[]{selectedMaTua, viTri, ghiChu, donGia, maSach});
        }

        // Gọi cập nhật bảng Sach_TacGia
        MyQueryDB myQueryDB = new MyQueryDB(this);
        myQueryDB.updateBookAuthors(maSach, selectedMaTacGia);

        db.close();
        Toast.makeText(this, "Đã lưu sách", Toast.LENGTH_SHORT).show();
        finish();
    }
}