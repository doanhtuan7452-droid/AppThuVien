package com.example.thuvien.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuvien.repository.BaseRepositoryTemplate;
import com.example.thuvien.interfaces.CatalogRepository;
import com.example.thuvien.models.ActivityLog;
import com.example.thuvien.models.Author;
import com.example.thuvien.models.Book;
import com.example.thuvien.models.BookDetail;
import com.example.thuvien.models.BookDisplay;
import com.example.thuvien.models.Title;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// DESIGN PATTERN: Repository
// Purpose: Encapsulate data-access logic behind repository contracts.
// Used in: MyQueryDB.java
// Benefit: Keeps persistence details out of UI components and supports safer substitutions.

public class MyQueryDB extends BaseRepositoryTemplate implements CatalogRepository {

    private static final String BOOK_STATUS_AVAILABLE = "Co san";
    private static final String BOOK_STATUS_LOST = "Mat";

    public MyQueryDB(Context context) {
        super(context);
    }

    public boolean addBook(Book book) {
        if (book == null || isBlank(book.getMaSach()) || isBlank(book.getMaTua()) || book.getDonGia() < 0) return false;
        return executeWrite(db -> {
            String maSach = book.getMaSach().trim();
            String maTua = book.getMaTua().trim();
            if (!existsById(db, "TuaSach", "MaTua", maTua) || existsById(db, "Sach", "MaSach", maSach)) return false;

            ContentValues values = new ContentValues();
            values.put("MaSach", maSach);
            values.put("MaTua", maTua);
            values.put("TrangThai", isBlank(book.getTrangThai()) ? BOOK_STATUS_AVAILABLE : book.getTrangThai().trim());
            values.put("ViTri", safeTrim(book.getViTri()));
            values.put("GhiChu", safeTrim(book.getGhiChu()));
            values.put("DonGia", book.getDonGia());
            return db.insert("Sach", null, values) != -1;
        });
    }

    public boolean updateBook(Book book) {
        if (book == null || isBlank(book.getMaSach()) || isBlank(book.getMaTua()) || book.getDonGia() < 0) return false;
        return executeWrite(db -> {
            if (!existsById(db, "Sach", "MaSach", book.getMaSach().trim()) || !existsById(db, "TuaSach", "MaTua", book.getMaTua().trim())) return false;
            ContentValues values = new ContentValues();
            values.put("MaTua", book.getMaTua().trim());
            values.put("TrangThai", isBlank(book.getTrangThai()) ? BOOK_STATUS_AVAILABLE : book.getTrangThai().trim());
            values.put("ViTri", safeTrim(book.getViTri()));
            values.put("GhiChu", safeTrim(book.getGhiChu()));
            values.put("DonGia", book.getDonGia());
            return db.update("Sach", values, "MaSach = ?", new String[]{book.getMaSach().trim()}) > 0;
        });
    }

    public boolean markBookAsLost(String maSach) {
        if (isBlank(maSach)) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("TrangThai", BOOK_STATUS_LOST);
            return db.update("Sach", values, "MaSach = ?", new String[]{maSach.trim()}) > 0;
        });
    }

    public List<Book> getAllBooks() {
        return executeRead(db -> {
            List<Book> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaSach, MaTua, TrangThai, ViTri, GhiChu, NgayNhap, DonGia FROM Sach ORDER BY MaSach", null)) {
                while (cursor.moveToNext()) {
                    list.add(new Book(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3),
                            cursor.getString(4), cursor.getString(5), cursor.isNull(6) ? 0 : cursor.getDouble(6)));
                }
            }
            return list;
        });
    }

    public boolean addAuthor(Author author) {
        if (author == null || isBlank(author.getMaTacGia()) || isBlank(author.getTenTacGia())) return false;
        return executeWrite(db -> {
            String maTacGia = author.getMaTacGia().trim();
            if (existsById(db, "TacGia", "MaTacGia", maTacGia)) return false;
            ContentValues values = new ContentValues();
            values.put("MaTacGia", maTacGia);
            values.put("TenTacGia", author.getTenTacGia().trim());
            values.put("QuocTich", safeTrim(author.getQuocTich()));
            values.put("NgaySinh", safeTrim(author.getNgaySinh()));
            return db.insert("TacGia", null, values) != -1;
        });
    }

    public boolean updateAuthor(Author author) {
        if (author == null || isBlank(author.getMaTacGia()) || isBlank(author.getTenTacGia())) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("TenTacGia", author.getTenTacGia().trim());
            values.put("QuocTich", safeTrim(author.getQuocTich()));
            values.put("NgaySinh", safeTrim(author.getNgaySinh()));
            return db.update("TacGia", values, "MaTacGia = ?", new String[]{author.getMaTacGia().trim()}) > 0;
        });
    }

    public boolean deleteAuthor(String maTacGia) {
        if (isBlank(maTacGia)) return false;
        return executeWrite(db -> {
            if (isAuthorLinked(db, maTacGia.trim())) return false;
            return db.delete("TacGia", "MaTacGia = ?", new String[]{maTacGia.trim()}) > 0;
        });
    }

    public List<Author> getAllAuthors() {
        return executeRead(db -> {
            List<Author> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaTacGia, TenTacGia, QuocTich, NgaySinh FROM TacGia ORDER BY TenTacGia", null)) {
                while (cursor.moveToNext()) {
                    list.add(new Author(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3)));
                }
            }
            return list;
        });
    }

    public boolean addTitle(Title title) {
        if (title == null || isBlank(title.getMaTua()) || isBlank(title.getTieuDe()) || title.getNamXuatBan() < 0 || title.getSoTrang() < 0) return false;
        return executeWrite(db -> {
            String maTua = title.getMaTua().trim();
            if (existsById(db, "TuaSach", "MaTua", maTua)) return false;
            ContentValues values = new ContentValues();
            values.put("MaTua", maTua);
            values.put("TieuDe", title.getTieuDe().trim());
            values.put("NhaXuatBan", safeTrim(title.getNhaXuatBan()));
            values.put("NamXuatBan", title.getNamXuatBan());
            values.put("MoTa", safeTrim(title.getMoTa()));
            values.put("NgonNgu", safeTrim(title.getNgonNgu()));
            values.put("SoTrang", title.getSoTrang());
            values.put("HinhAnh", safeTrim(title.getHinhAnh()));
            return db.insert("TuaSach", null, values) != -1;
        });
    }

    public boolean updateTitle(Title title) {
        if (title == null || isBlank(title.getMaTua()) || isBlank(title.getTieuDe()) || title.getNamXuatBan() < 0 || title.getSoTrang() < 0) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("TieuDe", title.getTieuDe().trim());
            values.put("NhaXuatBan", safeTrim(title.getNhaXuatBan()));
            values.put("NamXuatBan", title.getNamXuatBan());
            values.put("MoTa", safeTrim(title.getMoTa()));
            values.put("NgonNgu", safeTrim(title.getNgonNgu()));
            values.put("SoTrang", title.getSoTrang());
            values.put("HinhAnh", safeTrim(title.getHinhAnh()));
            return db.update("TuaSach", values, "MaTua = ?", new String[]{title.getMaTua().trim()}) > 0;
        });
    }

    public boolean deleteTitle(String maTua) {
        if (isBlank(maTua)) return false;
        return executeTransaction(db -> { // Dùng Transaction vì liên quan nhiều bảng
            try (Cursor cursor = db.rawQuery("SELECT 1 FROM Sach WHERE MaTua = ? LIMIT 1", new String[]{maTua.trim()})) {
                if (cursor.moveToFirst()) return false;
            }
            db.delete("TuaSach_TacGia", "MaTua = ?", new String[]{maTua.trim()});
            return db.delete("TuaSach", "MaTua = ?", new String[]{maTua.trim()}) > 0;
        });
    }

    public List<Title> getAllTitles() {
        return executeRead(db -> {
            List<Title> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaTua, TieuDe, NhaXuatBan, NamXuatBan, MoTa, NgonNgu, SoTrang, HinhAnh FROM TuaSach ORDER BY TieuDe", null)) {
                while (cursor.moveToNext()) {
                    list.add(new Title(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.isNull(3) ? 0 : cursor.getInt(3),
                            cursor.getString(4), cursor.getString(5), cursor.isNull(6) ? 0 : cursor.getInt(6), cursor.getString(7)));
                }
            }
            return list;
        });
    }

    public List<BookDisplay> getAllBookDisplays() {
        return executeRead(db -> {
            List<BookDisplay> list = new ArrayList<>();
            String query = "SELECT s.MaSach, t.TieuDe, t.HinhAnh, GROUP_CONCAT(a.TenTacGia, ', ') AS TacGia " +
                    "FROM Sach s LEFT JOIN TuaSach t ON s.MaTua = t.MaTua LEFT JOIN Sach_TacGia st ON s.MaSach = st.MaSach " +
                    "LEFT JOIN TacGia a ON st.MaTacGia = a.MaTacGia GROUP BY s.MaSach, t.TieuDe, t.HinhAnh ORDER BY s.MaSach";
            try (Cursor cursor = db.rawQuery(query, null)) {
                while (cursor.moveToNext()) {
                    list.add(new BookDisplay(cursor.getString(0), cursor.isNull(1) ? "[Da xoa]" : cursor.getString(1),
                            cursor.isNull(3) ? "[Khong ro]" : cursor.getString(3), cursor.isNull(2) ? "ic_book_placeholder" : cursor.getString(2)));
                }
            }
            return list;
        });
    }

    public BookDetail getBookDetail(String maSach) {
        if (isBlank(maSach)) return null;
        return executeRead(db -> {
            String query = "SELECT s.MaSach, t.TieuDe, t.MoTa, t.NgonNgu, t.NhaXuatBan, t.SoTrang, t.NamXuatBan, " +
                    "GROUP_CONCAT(a.TenTacGia, ', ') AS TacGia, t.HinhAnh, s.TrangThai, s.ViTri, s.DonGia FROM Sach s " +
                    "LEFT JOIN TuaSach t ON s.MaTua = t.MaTua LEFT JOIN Sach_TacGia st ON s.MaSach = st.MaSach " +
                    "LEFT JOIN TacGia a ON st.MaTacGia = a.MaTacGia WHERE s.MaSach = ? " +
                    "GROUP BY s.MaSach, t.TieuDe, t.MoTa, t.NgonNgu, t.NhaXuatBan, t.SoTrang, t.NamXuatBan, t.HinhAnh, s.TrangThai, s.ViTri, s.DonGia";
            try (Cursor cursor = db.rawQuery(query, new String[]{maSach.trim()})) {
                if (!cursor.moveToFirst()) return null;
                return new BookDetail(cursor.getString(0), cursor.isNull(1) ? "" : cursor.getString(1), cursor.isNull(2) ? "" : cursor.getString(2),
                        cursor.isNull(3) ? "" : cursor.getString(3), cursor.isNull(4) ? "" : cursor.getString(4), cursor.isNull(5) ? 0 : cursor.getInt(5),
                        cursor.isNull(6) ? 0 : cursor.getInt(6), cursor.isNull(7) ? "[Khong ro]" : cursor.getString(7),
                        cursor.isNull(8) ? "ic_book_placeholder" : cursor.getString(8), cursor.isNull(9) ? "" : cursor.getString(9),
                        cursor.isNull(10) ? "" : cursor.getString(10), cursor.isNull(11) ? 0 : cursor.getDouble(11));
            }
        });
    }

    public boolean updateTitleAuthors(String maTua, List<String> listMaTacGia) {
        if (isBlank(maTua)) return false;
        return executeTransaction(db -> {
            try {
                db.delete("TuaSach_TacGia", "MaTua = ?", new String[]{maTua.trim()});
                if (listMaTacGia != null) {
                    Set<String> distinctAuthors = new LinkedHashSet<>(listMaTacGia);
                    for (String maTacGia : distinctAuthors) {
                        if (isBlank(maTacGia)) continue;
                        ContentValues values = new ContentValues();
                        values.put("MaTua", maTua.trim());
                        values.put("MaTacGia", maTacGia.trim());
                        db.insert("TuaSach_TacGia", null, values);
                    }
                }
                return true; // Nếu trả về true, Template Method sẽ gọi db.setTransactionSuccessful()
            } catch (Exception e) {
                return false; // Rollback
            }
        });
    }

    public boolean ensureTitleAuthorLinks(String maTua, List<String> listMaTacGia) {
        if (isBlank(maTua) || listMaTacGia == null || listMaTacGia.isEmpty()) return false;
        return executeTransaction(db -> {
            try {
                Set<String> distinctAuthors = new LinkedHashSet<>(listMaTacGia);
                for (String maTacGia : distinctAuthors) {
                    if (isBlank(maTacGia)) continue;
                    ContentValues values = new ContentValues();
                    values.put("MaTua", maTua.trim());
                    values.put("MaTacGia", maTacGia.trim());
                    db.insertWithOnConflict("TuaSach_TacGia", null, values, SQLiteDatabase.CONFLICT_IGNORE);
                }
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public boolean updateBookAuthors(String maSach, List<String> listMaTacGia) {
        if (isBlank(maSach)) return false;
        return executeTransaction(db -> {
            try {
                db.delete("Sach_TacGia", "MaSach = ?", new String[]{maSach.trim()});
                if (listMaTacGia != null) {
                    Set<String> distinctAuthors = new LinkedHashSet<>(listMaTacGia);
                    for (String maTacGia : distinctAuthors) {
                        if (isBlank(maTacGia)) continue;
                        ContentValues values = new ContentValues();
                        values.put("MaSach", maSach.trim());
                        values.put("MaTacGia", maTacGia.trim());
                        db.insert("Sach_TacGia", null, values);
                    }
                }
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public List<String> getAuthorsByBook(String maSach) {
        if (isBlank(maSach)) return new ArrayList<>();
        return executeRead(db -> {
            List<String> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaTacGia FROM Sach_TacGia WHERE MaSach = ?", new String[]{maSach.trim()})) {
                while (cursor.moveToNext()) {
                    list.add(cursor.getString(0));
                }
            }
            return list;
        });
    }

    public List<ActivityLog> getAllActivityLogs() {
        return executeRead(db -> {
            List<ActivityLog> logs = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaHoatDong, TenDangNhap, Bang, LoaiHanhDong, NoiDung, ThoiGian FROM LichSuHoatDong ORDER BY ThoiGian DESC", null)) {
                while (cursor.moveToNext()) {
                    logs.add(new ActivityLog(cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                            cursor.getString(3), cursor.getString(4), cursor.getString(5)));
                }
            }
            return logs;
        });
    }

    private boolean existsById(SQLiteDatabase db, String table, String idColumn, String idValue) {
        try (Cursor cursor = db.rawQuery("SELECT 1 FROM " + table + " WHERE " + idColumn + " = ? LIMIT 1", new String[]{idValue})) {
            return cursor.moveToFirst();
        }
    }

    private boolean isAuthorLinked(SQLiteDatabase db, String maTacGia) {
        try (Cursor cursor1 = db.rawQuery("SELECT 1 FROM TuaSach_TacGia WHERE MaTacGia = ? LIMIT 1", new String[]{maTacGia})) {
            if (cursor1.moveToFirst()) return true;
        }
        try (Cursor cursor2 = db.rawQuery("SELECT 1 FROM Sach_TacGia WHERE MaTacGia = ? LIMIT 1", new String[]{maTacGia})) {
            return cursor2.moveToFirst();
        }
    }

    private String safeTrim(String value) {
        return value == null ? null : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

