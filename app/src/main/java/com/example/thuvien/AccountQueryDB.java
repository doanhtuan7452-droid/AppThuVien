package com.example.thuvien;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class AccountQueryDB {

    private LibraryDatabase dbHelper;

    public AccountQueryDB(Context context) {
        dbHelper = new LibraryDatabase(context);
    }

    // Thêm admin mới
    public void addAdmin(Admin admin) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenDangNhap", admin.getTenDangNhap());
        values.put("MatKhau", admin.getMatKhau());
        values.put("HoTen", admin.getHoTen());
        values.put("VaiTro", admin.getVaiTro());
        db.insert("Admin", null, values);
        db.close();
    }

    // Cập nhật thông tin admin
    public void updateAdmin(Admin admin) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MatKhau", admin.getMatKhau());
        values.put("HoTen", admin.getHoTen());
        values.put("VaiTro", admin.getVaiTro());
        db.update("Admin", values, "TenDangNhap = ?", new String[]{admin.getTenDangNhap()});
        db.close();
    }

    // Xóa admin
    public void deleteAdmin(String tenDangNhap) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("Admin", "TenDangNhap = ?", new String[]{tenDangNhap});
        db.close();
    }

    // Lấy danh sách tất cả admin
    public List<Admin> getAllAdmins() {
        List<Admin> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Admin", null);
        if (cursor.moveToFirst()) {
            do {
                Admin admin = new Admin(
                        cursor.getString(0), // TenDangNhap
                        cursor.getString(1), // MatKhau
                        cursor.getString(2), // HoTen
                        cursor.getString(3)  // VaiTro
                );
                list.add(admin);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // Tìm kiếm admin theo tên đăng nhập
    public Admin getAdminByUsername(String tenDangNhap) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Admin WHERE TenDangNhap = ?", new String[]{tenDangNhap});
        Admin admin = null;
        if (cursor.moveToFirst()) {
            admin = new Admin(
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3)
            );
        }
        cursor.close();
        db.close();
        return admin;
    }

    // Kiểm tra đăng nhập
    public boolean checkLogin(String tenDangNhap, String matKhau) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Admin WHERE TenDangNhap = ? AND MatKhau = ?",
                new String[]{tenDangNhap, matKhau});
        boolean result = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return result;
    }

    // Thêm thẻ thư viện
    public void addAccount(TheThuVien account) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MaThe", account.getMaThe());
        values.put("MSSV", account.getMssv());
        values.put("HoTen", account.getHoTen());
        values.put("Email", account.getEmail());
        values.put("SoDienThoai", account.getSoDienThoai());
        values.put("Lop", account.getLop());
        values.put("Khoa", account.getKhoa());
        db.insert("TheThuVien", null, values);
    }

    // Cập nhật thẻ thư viện
    public void updateAccount(TheThuVien account) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("HoTen", account.getHoTen());
        values.put("Email", account.getEmail());
        values.put("SoDienThoai", account.getSoDienThoai());
        values.put("Lop", account.getLop());
        values.put("Khoa", account.getKhoa());

        db.update("TheThuVien", values, "MaThe = ?", new String[]{account.getMaThe()});
    }

    // Chuyển trạng thái thẻ thành "Khóa"
    public void disableAccount(String maThe) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TrangThai", "Khóa");
        db.update("TheThuVien", values, "MaThe = ?", new String[]{maThe});
    }

    // Lấy danh sách tất cả thẻ
    public List<TheThuVien> getAllAccounts() {
        List<TheThuVien> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM TheThuVien", null);
        if (cursor.moveToFirst()) {
            do {
                TheThuVien account = new TheThuVien(
                        cursor.getString(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3),
                        cursor.getString(4), cursor.getString(5),
                        cursor.getString(6), cursor.getString(8)
                );
                list.add(account);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}