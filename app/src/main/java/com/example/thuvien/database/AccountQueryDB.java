package com.example.thuvien.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuvien.repository.BaseRepositoryTemplate;
import com.example.thuvien.interfaces.AccountRepository;
import com.example.thuvien.models.Admin;
import com.example.thuvien.models.TheThuVien;

import java.util.ArrayList;
import java.util.List;

// DESIGN PATTERN: Repository
// Purpose: Encapsulate data-access logic behind repository contracts.
// Used in: AccountQueryDB.java
// Benefit: Keeps persistence details out of UI components and supports safer substitutions.

public class AccountQueryDB extends BaseRepositoryTemplate implements AccountRepository {

    private static final String CARD_STATUS_ACTIVE = "Hoat dong";
    private static final String CARD_STATUS_LOCKED = "Khoa";

    public AccountQueryDB(Context context) {
        super(context);
    }

    public boolean addAdmin(Admin admin) {
        if (admin == null || isBlank(admin.getTenDangNhap()) || isBlank(admin.getMatKhau())) {
            return false;
        }
        return executeWrite(db -> {
            if (recordExists(db, "Admin", "TenDangNhap", admin.getTenDangNhap().trim())) {
                return false;
            }
            ContentValues values = new ContentValues();
            values.put("TenDangNhap", admin.getTenDangNhap().trim());
            values.put("MatKhau", admin.getMatKhau().trim());
            values.put("HoTen", safeTrim(admin.getHoTen()));
            values.put("VaiTro", normalizeRole(admin.getVaiTro()));
            return db.insert("Admin", null, values) != -1;
        });
    }

    public boolean updateAdmin(Admin admin) {
        if (admin == null || isBlank(admin.getTenDangNhap()) || isBlank(admin.getMatKhau())) {
            return false;
        }
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("MatKhau", admin.getMatKhau().trim());
            values.put("HoTen", safeTrim(admin.getHoTen()));
            values.put("VaiTro", normalizeRole(admin.getVaiTro()));
            return db.update("Admin", values, "TenDangNhap = ?", new String[]{admin.getTenDangNhap().trim()}) > 0;
        });
    }

    public boolean deleteAdmin(String tenDangNhap) {
        if (isBlank(tenDangNhap)) return false;
        String username = tenDangNhap.trim();
        if ("admin".equalsIgnoreCase(username)) return false;

        return executeWrite(db -> {
            try (Cursor countCursor = db.rawQuery("SELECT COUNT(*) FROM Admin", null)) {
                if (countCursor.moveToFirst() && countCursor.getInt(0) <= 1) {
                    return false;
                }
            }
            return db.delete("Admin", "TenDangNhap = ?", new String[]{username}) > 0;
        });
    }

    public List<Admin> getAllAdmins() {
        return executeRead(db -> {
            List<Admin> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT TenDangNhap, MatKhau, HoTen, VaiTro FROM Admin ORDER BY TenDangNhap", null)) {
                while (cursor.moveToNext()) {
                    list.add(new Admin(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3)));
                }
            }
            return list;
        });
    }

    public Admin getAdminByUsername(String tenDangNhap) {
        if (isBlank(tenDangNhap)) return null;
        return executeRead(db -> {
            try (Cursor cursor = db.rawQuery("SELECT TenDangNhap, MatKhau, HoTen, VaiTro FROM Admin WHERE TenDangNhap = ?", new String[]{tenDangNhap.trim()})) {
                if (!cursor.moveToFirst()) return null;
                return new Admin(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3));
            }
        });
    }

    public boolean checkLogin(String tenDangNhap, String matKhau) {
        if (isBlank(tenDangNhap) || isBlank(matKhau)) return false;
        return executeRead(db -> {
            try (Cursor cursor = db.rawQuery("SELECT 1 FROM Admin WHERE TenDangNhap = ? AND MatKhau = ?", new String[]{tenDangNhap.trim(), matKhau.trim()})) {
                return cursor.moveToFirst();
            }
        });
    }

    public boolean addAccount(TheThuVien account) {
        if (account == null || isBlank(account.getMaThe()) || isBlank(account.getMssv()) || isBlank(account.getHoTen())) {
            return false;
        }
        return executeWrite(db -> {
            String maThe = account.getMaThe().trim();
            String mssv = account.getMssv().trim();
            if (recordExists(db, "TheThuVien", "MaThe", maThe) || recordExists(db, "TheThuVien", "MSSV", mssv)) {
                return false;
            }
            ContentValues values = new ContentValues();
            values.put("MaThe", maThe);
            values.put("MSSV", mssv);
            values.put("HoTen", account.getHoTen().trim());
            values.put("Email", safeTrim(account.getEmail()));
            values.put("SoDienThoai", safeTrim(account.getSoDienThoai()));
            values.put("Lop", safeTrim(account.getLop()));
            values.put("Khoa", safeTrim(account.getKhoa()));
            values.put("TrangThai", CARD_STATUS_ACTIVE);
            return db.insert("TheThuVien", null, values) != -1;
        });
    }

    public boolean updateAccount(TheThuVien account) {
        if (account == null || isBlank(account.getMaThe()) || isBlank(account.getHoTen())) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("HoTen", account.getHoTen().trim());
            values.put("Email", safeTrim(account.getEmail()));
            values.put("SoDienThoai", safeTrim(account.getSoDienThoai()));
            values.put("Lop", safeTrim(account.getLop()));
            values.put("Khoa", safeTrim(account.getKhoa()));
            return db.update("TheThuVien", values, "MaThe = ?", new String[]{account.getMaThe().trim()}) > 0;
        });
    }

    public boolean disableAccount(String maThe) {
        if (isBlank(maThe)) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("TrangThai", CARD_STATUS_LOCKED);
            return db.update("TheThuVien", values, "MaThe = ?", new String[]{maThe.trim()}) > 0;
        });
    }

    public List<TheThuVien> getAllAccounts() {
        return executeRead(db -> {
            List<TheThuVien> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaThe, MSSV, HoTen, Email, SoDienThoai, Lop, Khoa, TrangThai FROM TheThuVien ORDER BY MaThe", null)) {
                while (cursor.moveToNext()) {
                    list.add(new TheThuVien(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3),
                            cursor.getString(4), cursor.getString(5), cursor.getString(6), cursor.getString(7)));
                }
            }
            return list;
        });
    }

    public boolean isAccountExists(String maThe) {
        if (isBlank(maThe)) return false;
        return executeRead(db -> recordExists(db, "TheThuVien", "MaThe", maThe.trim()));
    }

    public boolean isAccountActive(String maThe) {
        if (isBlank(maThe)) return false;
        return executeRead(db -> {
            try (Cursor cursor = db.rawQuery("SELECT 1 FROM TheThuVien WHERE MaThe = ? AND TrangThai = ?", new String[]{maThe.trim(), CARD_STATUS_ACTIVE})) {
                return cursor.moveToFirst();
            }
        });
    }

    private boolean recordExists(SQLiteDatabase db, String table, String column, String value) {
        try (Cursor cursor = db.rawQuery("SELECT 1 FROM " + table + " WHERE " + column + " = ? LIMIT 1", new String[]{value})) {
            return cursor.moveToFirst();
        }
    }

    private String normalizeRole(String role) {
        return isBlank(role) ? "ThuThu" : role.trim();
    }

    private String safeTrim(String value) {
        return value == null ? null : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

