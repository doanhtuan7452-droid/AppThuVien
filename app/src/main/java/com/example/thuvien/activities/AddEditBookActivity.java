package com.example.thuvien.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.thuvien.database.LibraryDatabase;
import com.example.thuvien.database.LibraryDatabaseProvider;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.Book;

import java.util.ArrayList;
import java.util.List;

public class AddEditBookActivity extends AppCompatActivity {

    private EditText edtMaSach;
    private EditText edtViTri;
    private EditText edtGhiChu;
    private EditText edtDonGia;
    private Spinner spinnerTuaSach;
    private Button btnChonTacGia;
    private Button btnLuu;
    private TextView tvTacGiaDuocChon;

    private String maSachSua = null;
    private String editingTrangThai = "Co san";
    private String selectedMaTua;
    private final List<String> selectedMaTacGia = new ArrayList<>();
    private final List<String> listMaTua = new ArrayList<>();

    private LibraryDatabase dbHelper;
    private LibraryServiceFacade libraryFacade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_add_edit_book);

        edtMaSach = findViewById(R.id.edtMaSach);
        edtViTri = findViewById(R.id.edtViTri);
        edtGhiChu = findViewById(R.id.edtGhiChu);
        edtDonGia = findViewById(R.id.edtDonGia);
        spinnerTuaSach = findViewById(R.id.spinnerTuaSach);
        btnChonTacGia = findViewById(R.id.btnChonTacGia);
        tvTacGiaDuocChon = findViewById(R.id.tvTacGiaDuocChon);
        btnLuu = findViewById(R.id.btnLuu);

        dbHelper = LibraryDatabaseProvider.getInstance(this);

        // DESIGN PATTERN: Facade
        // Purpose: Keep Activity focused on form flow while facade handles data operations.
        // Used in: AddEditBookActivity
        // Benefit: Reduces direct coupling to multiple low-level query classes.
        libraryFacade = LibraryServiceFacade.createDefault(this);

        loadTuaSachToSpinner();
        btnChonTacGia.setOnClickListener(v -> showTacGiaDialog());
        btnLuu.setOnClickListener(v -> saveBook());

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("book")) {
            Book editingBook = extractBook(intent);
            if (editingBook != null) {
                populateFormForEdit(editingBook);
            }
        }
    }

    @SuppressWarnings("deprecation")
    private Book extractBook(Intent intent) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return intent.getSerializableExtra("book", Book.class);
        }
        Object rawBook = intent.getSerializableExtra("book");
        return rawBook instanceof Book ? (Book) rawBook : null;
    }

    private void populateFormForEdit(Book book) {
        if (book == null) {
            return;
        }

        maSachSua = book.getMaSach();
        editingTrangThai = book.getTrangThai();

        edtMaSach.setText(book.getMaSach());
        edtMaSach.setEnabled(false);
        edtViTri.setText(safeText(book.getViTri()));
        edtGhiChu.setText(safeText(book.getGhiChu()));
        edtDonGia.setText(String.valueOf(book.getDonGia()));

        int tuaIndex = listMaTua.indexOf(book.getMaTua());
        if (tuaIndex >= 0) {
            spinnerTuaSach.setSelection(tuaIndex);
        }

        selectedMaTacGia.clear();
        selectedMaTacGia.addAll(libraryFacade.getAuthorsByBook(maSachSua));
        refreshSelectedAuthorsLabel();
    }

    private void loadTuaSachToSpinner() {
        listMaTua.clear();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = null;
        List<String> titles = new ArrayList<>();
        try {
            cursor = db.rawQuery("SELECT MaTua, TieuDe FROM TuaSach ORDER BY TieuDe", null);
            while (cursor.moveToNext()) {
                String maTua = cursor.getString(0);
                String title = cursor.getString(1);
                listMaTua.add(maTua);
                titles.add(title);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, titles);
        spinnerTuaSach.setAdapter(adapter);

        if (!titles.isEmpty()) {
            selectedMaTua = listMaTua.get(0);
        } else {
            selectedMaTua = null;
        }

        spinnerTuaSach.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position >= 0 && position < listMaTua.size()) {
                    selectedMaTua = listMaTua.get(position);
                } else {
                    selectedMaTua = null;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedMaTua = null;
            }
        });
    }

    private void showTacGiaDialog() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = null;
        List<String> tenTacGias = new ArrayList<>();
        List<String> maTacGias = new ArrayList<>();
        try {
            cursor = db.rawQuery("SELECT MaTacGia, TenTacGia FROM TacGia ORDER BY TenTacGia", null);
            while (cursor.moveToNext()) {
                maTacGias.add(cursor.getString(0));
                tenTacGias.add(cursor.getString(1));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        if (maTacGias.isEmpty()) {
            Toast.makeText(this, "Chua co tac gia. Hay tao tac gia truoc", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean[] checkedItems = new boolean[maTacGias.size()];
        for (int i = 0; i < maTacGias.size(); i++) {
            checkedItems[i] = selectedMaTacGia.contains(maTacGias.get(i));
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Chon tac gia");
        builder.setMultiChoiceItems(tenTacGias.toArray(new String[0]), checkedItems, (dialog, which, isChecked) -> {
            String ma = maTacGias.get(which);
            if (isChecked) {
                if (!selectedMaTacGia.contains(ma)) {
                    selectedMaTacGia.add(ma);
                }
            } else {
                selectedMaTacGia.remove(ma);
            }
        });

        builder.setPositiveButton("OK", (dialog, which) -> refreshSelectedAuthorsLabel());
        builder.setNegativeButton("Huy", null);
        builder.create().show();
    }

    private void refreshSelectedAuthorsLabel() {
        if (selectedMaTacGia.isEmpty()) {
            tvTacGiaDuocChon.setText("Chua chon tac gia");
            return;
        }

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        List<String> names = new ArrayList<>();
        Cursor cursor = null;
        try {
            for (String maTacGia : selectedMaTacGia) {
                cursor = db.rawQuery("SELECT TenTacGia FROM TacGia WHERE MaTacGia = ?", new String[]{maTacGia});
                if (cursor.moveToFirst()) {
                    names.add(cursor.getString(0));
                }
                cursor.close();
                cursor = null;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        tvTacGiaDuocChon.setText("Tac gia: " + TextUtils.join(", ", names));
    }

    private void saveBook() {
        String maSach = edtMaSach.getText().toString().trim();
        String viTri = edtViTri.getText().toString().trim();
        String ghiChu = edtGhiChu.getText().toString().trim();
        String donGiaStr = edtDonGia.getText().toString().trim();

        if (maSachSua != null) {
            maSach = maSachSua;
        }

        if (maSach.isEmpty() || selectedMaTua == null || selectedMaTacGia.isEmpty() || donGiaStr.isEmpty()) {
            Toast.makeText(this, "Vui long dien day du thong tin bat buoc", Toast.LENGTH_SHORT).show();
            return;
        }

        double donGia;
        try {
            donGia = Double.parseDouble(donGiaStr);
            if (donGia < 0) {
                Toast.makeText(this, "Don gia khong hop le", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Don gia khong hop le", Toast.LENGTH_SHORT).show();
            return;
        }

        String trangThai = maSachSua == null ? "Co san" : safeText(editingTrangThai);
        Book book = new Book.Builder()
                .maSach(maSach)
                .maTua(selectedMaTua)
                .trangThai(trangThai)
                .viTri(viTri)
                .ghiChu(ghiChu)
                .ngayNhap(null)
                .donGia(donGia)
                .build();

        boolean bookSaved;
        if (maSachSua == null) {
            bookSaved = libraryFacade.addBook(book);
        } else {
            bookSaved = libraryFacade.updateBook(book);
        }

        if (!bookSaved) {
            Toast.makeText(this, "Khong the luu sach. Kiem tra ma sach va du lieu lien quan", Toast.LENGTH_LONG).show();
            return;
        }

        boolean bookAuthorSaved = libraryFacade.updateBookAuthors(maSach, selectedMaTacGia);
        boolean titleAuthorLinked = libraryFacade.ensureTitleAuthorLinks(selectedMaTua, selectedMaTacGia);
        if (!bookAuthorSaved || !titleAuthorLinked) {
            Toast.makeText(this, "Sach da luu, nhung cap nhat lien ket tac gia chua day du", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Da luu sach thanh cong", Toast.LENGTH_SHORT).show();
        }

        finish();
    }

    private String safeText(String value) {
        return value == null ? "" : value;
    }
}
