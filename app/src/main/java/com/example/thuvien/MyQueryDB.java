package com.example.thuvien;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuvien.Book;

import java.util.ArrayList;
import java.util.List;

public class MyQueryDB {

    private final LibraryDatabase dbHelper;

    public MyQueryDB(Context context) {
        dbHelper = new LibraryDatabase(context);
    }

    //Book
    public void addBook(Book book) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MaSach", book.getMaSach());
        values.put("MaTua", book.getMaTua());
        values.put("TrangThai", book.getTrangThai());
        values.put("ViTri", book.getViTri());
        values.put("GhiChu", book.getGhiChu());
        values.put("DonGia", book.getDonGia());

        db.insert("Sach", null, values);
        db.close();
    }

    public void updateBook(Book book) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MaTua", book.getMaTua());
        values.put("TrangThai", book.getTrangThai());
        values.put("ViTri", book.getViTri());
        values.put("GhiChu", book.getGhiChu());
        values.put("DonGia", book.getDonGia());

        db.update("Sach", values, "MaSach=?", new String[]{book.getMaSach()});
        db.close();
    }

    public void markBookAsLost(String maSach) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TrangThai", "Mất");
        db.update("Sach", values, "MaSach=?", new String[]{maSach});
        db.close();
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Sach", null);

        if (cursor.moveToFirst()) {
            do {
                list.add(new Book(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getDouble(6)
                ));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }

    // Author
    public void addAuthor(Author author) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MaTacGia", author.getMaTacGia());
        values.put("TenTacGia", author.getTenTacGia());
        values.put("QuocTich", author.getQuocTich());
        values.put("NgaySinh", author.getNgaySinh());
        db.insert("TacGia", null, values);
        db.close();
    }

    public void updateAuthor(Author author) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenTacGia", author.getTenTacGia());
        values.put("QuocTich", author.getQuocTich());
        values.put("NgaySinh", author.getNgaySinh());
        db.update("TacGia", values, "MaTacGia=?", new String[]{author.getMaTacGia()});
        db.close();
    }

    public void deleteAuthor(String maTacGia) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("TacGia", "MaTacGia=?", new String[]{maTacGia});
        db.close();
    }

    public List<Author> getAllAuthors() {
        List<Author> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM TacGia", null);
        while (c.moveToNext()) {
            list.add(new Author(
                    c.getString(0), c.getString(1),
                    c.getString(2), c.getString(3)
            ));
        }
        c.close();
        db.close();
        return list;
    }

    // Title
    public void addTitle(Title title) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("MaTua", title.getMaTua());
        v.put("TieuDe", title.getTieuDe());
        v.put("NhaXuatBan", title.getNhaXuatBan());
        v.put("NamXuatBan", title.getNamXuatBan());
        v.put("MoTa", title.getMoTa());
        v.put("NgonNgu", title.getNgonNgu());
        v.put("SoTrang", title.getSoTrang());
        v.put("HinhAnh", title.getHinhAnh());
        db.insert("TuaSach", null, v);
        db.close();
    }

    public void updateTitle(Title title) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("TieuDe", title.getTieuDe());
        v.put("NhaXuatBan", title.getNhaXuatBan());
        v.put("NamXuatBan", title.getNamXuatBan());
        v.put("MoTa", title.getMoTa());
        v.put("NgonNgu", title.getNgonNgu());
        v.put("SoTrang", title.getSoTrang());
        v.put("HinhAnh", title.getHinhAnh());
        db.update("TuaSach", v, "MaTua=?", new String[]{title.getMaTua()});
        db.close();
    }

    public void deleteTitle(String maTua) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("TuaSach", "MaTua=?", new String[]{maTua});
        db.close();
    }

    public List<Title> getAllTitles() {
        List<Title> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM TuaSach", null);
        while (c.moveToNext()) {
            list.add(new Title(
                    c.getString(0), c.getString(1), c.getString(2),
                    c.getInt(3), c.getString(4), c.getString(5),
                    c.getInt(6), c.getString(7)
            ));
        }
        c.close();
        db.close();
        return list;
    }
    //Display
    public List<BookDisplay> getAllBookDisplays() {
        List<BookDisplay> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT s.MaSach, t.TieuDe, t.HinhAnh, " +
                "GROUP_CONCAT(a.TenTacGia, ', ') as TacGia " +
                "FROM Sach s " +
                "LEFT JOIN TuaSach t ON s.MaTua = t.MaTua " +
                "LEFT JOIN Sach_TacGia st ON s.MaSach = st.MaSach " +
                "LEFT JOIN TacGia a ON st.MaTacGia = a.MaTacGia " +
                "GROUP BY s.MaSach";

        Cursor c = db.rawQuery(query, null);
        while (c.moveToNext()) {
            String maSach = c.getString(0);
            String tieuDe = c.isNull(1) ? "[Đã xóa]" : c.getString(1);
            String hinhAnh = c.isNull(2) ? "ic_launcher_background" : c.getString(2);
            String tacGia = c.isNull(3) ? "[Không rõ]" : c.getString(3);

            list.add(new BookDisplay(maSach, tieuDe, tacGia, hinhAnh));
        }

        c.close();
        return list;
    }


    public BookDetail getBookDetail(String maSach) {
    SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT s.MaSach, t.TieuDe, t.MoTa, t.NgonNgu, t.NhaXuatBan, t.SoTrang, t.NamXuatBan, " +
                "GROUP_CONCAT(a.TenTacGia, ', ') as TacGia, t.HinhAnh, s.TrangThai, s.ViTri, s.DonGia " +
                "FROM Sach s " +
                "LEFT JOIN TuaSach t ON s.MaTua = t.MaTua " +
                "LEFT JOIN Sach_TacGia st ON s.MaSach = st.MaSach " +
                "LEFT JOIN TacGia a ON st.MaTacGia = a.MaTacGia " +
                "WHERE s.MaSach = ? " +
                "GROUP BY s.MaSach";
        Cursor c = db.rawQuery(query, new String[]{maSach});
    if (c.moveToFirst()) {
        BookDetail b = new BookDetail(
                c.getString(0), c.getString(1), c.getString(2), c.getString(3),
                c.getString(4), c.getInt(5), c.getInt(6), c.getString(7), c.getString(8),
                c.getString(9), c.getString(10), c.getDouble(11)
        );
        c.close();
        return b;
    }
    c.close();
    return null;
}


    // Cập nhật danh sách tác giả cho một tựa sách (MaTua)*
    public void updateTitleAuthors(String maTua, List<String> listMaTacGia) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Xóa các liên kết cũ giữa MaTua và các MaTacGia
        db.delete("TuaSach_TacGia", "MaTua = ?", new String[]{maTua});

        // Thêm lại các liên kết mới
        for (String maTacGia : listMaTacGia) {
            ContentValues values = new ContentValues();
            values.put("MaTua", maTua);
            values.put("MaTacGia", maTacGia);
            db.insert("TuaSach_TacGia", null, values);
        }

        db.close();
    }

    // Cập nhật danh sách tác giả cho một sách
    public void updateBookAuthors(String maSach, List<String> listMaTacGia) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("Sach_TacGia", "MaSach = ?", new String[]{maSach});

        for (String maTacGia : listMaTacGia) {
            ContentValues values = new ContentValues();
            values.put("MaSach", maSach);
            values.put("MaTacGia", maTacGia);
            db.insert("Sach_TacGia", null, values);
        }

        db.close();
    }

    //Lấy tác giả theo sách
    public List<String> getAuthorsByBook(String maSach) {
        List<String> list = new ArrayList<>();
        if (maSach == null) return list;

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT MaTacGia FROM Sach_TacGia WHERE MaSach=?", new String[]{maSach});
        while (c.moveToNext()) {
            list.add(c.getString(0));
        }
        c.close();
        db.close();
        return list;
    }

    public List<ActivityLog> getAllActivityLogs() {
        List<ActivityLog> logs = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM LichSuHoatDong ORDER BY ThoiGian DESC", null);
        while (c.moveToNext()) {
            logs.add(new ActivityLog(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3),
                    c.getString(4),
                    c.getString(5)
            ));
        }

        c.close();
        //db.close();
        return logs;
    }

}