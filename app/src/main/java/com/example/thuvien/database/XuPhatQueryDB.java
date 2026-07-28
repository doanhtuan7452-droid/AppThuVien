package com.example.thuvien.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuvien.repository.BaseRepositoryTemplate;
import com.example.thuvien.interfaces.FineRepository;
import com.example.thuvien.models.XuPhat;

import java.util.ArrayList;
import java.util.List;

// DESIGN PATTERN: Repository
// Purpose: Encapsulate data-access logic behind repository contracts.
// Used in: XuPhatQueryDB.java
// Benefit: Keeps persistence details out of UI components and supports safer substitutions.
public class XuPhatQueryDB extends BaseRepositoryTemplate implements FineRepository {

    public XuPhatQueryDB(Context context) {
        super(context);
    }

    public boolean addXuPhat(int maChiTiet, String lyDo, double soTien) {
        if (maChiTiet <= 0 || lyDo == null || lyDo.trim().isEmpty() || soTien <= 0) return false;
        return executeWrite(db -> {
            if (!isMuonTraDetailExists(db, maChiTiet)) return false;
            ContentValues values = new ContentValues();
            values.put("MaChiTiet", maChiTiet);
            values.put("LyDo", lyDo.trim());
            values.put("SoTienPhat", soTien);
            return db.insert("XuPhat", null, values) != -1;
        });
    }

    public boolean addXuPhatByMaPhieu(String maPhieu, String lyDo, double soTien) {
        if (maPhieu == null || maPhieu.trim().isEmpty() || lyDo == null || lyDo.trim().isEmpty() || soTien <= 0) return false;
        return executeWrite(db -> {
            try (Cursor cursor = db.rawQuery("SELECT MaChiTiet FROM ChiTietMuonTra WHERE MaPhieu = ? ORDER BY MaChiTiet DESC LIMIT 1", new String[]{maPhieu.trim()})) {
                if (!cursor.moveToFirst()) return false;
                int maChiTiet = cursor.getInt(0);
                ContentValues values = new ContentValues();
                values.put("MaChiTiet", maChiTiet);
                values.put("LyDo", lyDo.trim());
                values.put("SoTienPhat", soTien);
                return db.insert("XuPhat", null, values) != -1;
            }
        });
    }

    public boolean updateXuPhat(int maPhat, String lyDo, double soTien) {
        if (maPhat <= 0 || lyDo == null || lyDo.trim().isEmpty() || soTien <= 0) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("LyDo", lyDo.trim());
            values.put("SoTienPhat", soTien);
            return db.update("XuPhat", values, "MaPhat = ?", new String[]{String.valueOf(maPhat)}) > 0;
        });
    }

    public boolean deleteXuPhat(int maPhat) {
        if (maPhat <= 0) return false;
        return executeWrite(db -> db.delete("XuPhat", "MaPhat = ?", new String[]{String.valueOf(maPhat)}) > 0);
    }

    public List<XuPhat> getAllXuPhat() {
        return executeRead(db -> {
            List<XuPhat> list = new ArrayList<>();
            try (Cursor cursor = db.rawQuery("SELECT MaPhat, MaChiTiet, LyDo, SoTienPhat, NgayPhat FROM XuPhat ORDER BY MaPhat DESC", null)) {
                while (cursor.moveToNext()) {
                    list.add(new XuPhat(cursor.getInt(0), cursor.getInt(1), cursor.getString(2), cursor.getDouble(3), cursor.getString(4)));
                }
            }
            return list;
        });
    }

    public String getMaPhieuByMaChiTiet(int maChiTiet) {
        if (maChiTiet <= 0) return null;
        return executeRead(db -> {
            try (Cursor cursor = db.rawQuery("SELECT MaPhieu FROM ChiTietMuonTra WHERE MaChiTiet = ? LIMIT 1", new String[]{String.valueOf(maChiTiet)})) {
                if (!cursor.moveToFirst()) return null;
                return cursor.getString(0);
            }
        });
    }

    private boolean isMuonTraDetailExists(SQLiteDatabase db, int maChiTiet) {
        try (Cursor cursor = db.rawQuery("SELECT 1 FROM ChiTietMuonTra WHERE MaChiTiet = ? LIMIT 1", new String[]{String.valueOf(maChiTiet)})) {
            return cursor.moveToFirst();
        }
    }
}


