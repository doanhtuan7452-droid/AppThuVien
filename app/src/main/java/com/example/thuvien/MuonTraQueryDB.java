package com.example.thuvien;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class MuonTraQueryDB {
    private final LibraryDatabase dbHelper;

    public MuonTraQueryDB(Context context) {
        dbHelper = new LibraryDatabase(context);
    }

    public void insertMuonTra(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Insert MuonTra
            ContentValues valuesMT = new ContentValues();
            valuesMT.put("MaPhieu", muonTra.maPhieu);
            valuesMT.put("MaThe", muonTra.maThe);
            valuesMT.put("NgayMuon", muonTra.ngayMuon);
            valuesMT.put("HanTra", muonTra.hanTra);
            db.insertOrThrow("MuonTra", null, valuesMT);

            // Insert ChiTietMuonTra (Không chèn MaChiTiet vì là AUTOINCREMENT)
            ContentValues valuesCT = new ContentValues();
            valuesCT.put("MaPhieu", muonTra.maPhieu);
            valuesCT.put("MaSach", maSach);
            if (ngayTra != null && !ngayTra.isEmpty()) {
                valuesCT.put("NgayTra", ngayTra);
            }
            long maChiTietID = db.insertOrThrow("ChiTietMuonTra", null, valuesCT); // Lấy MaChiTiet mới sinh

            // Insert TienCoc (Không chèn MaCoc vì là AUTOINCREMENT)
            ContentValues valuesCoc = new ContentValues();
            valuesCoc.put("MaChiTiet", (int) maChiTietID);
            valuesCoc.put("SoTienCoc", soTienCoc);
            valuesCoc.put("DaHoanTien", daHoanTien);
            db.insertOrThrow("TienCoc", null, valuesCoc);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
    }

    public List<MuonTraFull> getAllMuonTraFull() {
        List<MuonTraFull> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String query = "SELECT mt.MaPhieu, mt.MaThe, mt.NgayMuon, mt.HanTra, " +
                "ct.MaChiTiet, ct.MaSach, ct.NgayTra, " +
                "tc.MaCoc, tc.SoTienCoc, tc.DaHoanTien " +
                "FROM MuonTra mt " +
                "JOIN ChiTietMuonTra ct ON mt.MaPhieu = ct.MaPhieu " +
                "JOIN TienCoc tc ON ct.MaChiTiet = tc.MaChiTiet";

        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                MuonTraFull item = new MuonTraFull(
                        cursor.getString(0),  // MaPhieu
                        cursor.getString(1),  // MaThe
                        cursor.getString(2),  // NgayMuon
                        cursor.getString(3),  // HanTra
                        cursor.getInt(4),     // MaChiTiet
                        cursor.getString(5),  // MaSach
                        cursor.getString(6),  // NgayTra
                        cursor.getInt(7),     // MaCoc
                        cursor.getDouble(8),  // SoTienCoc
                        cursor.getInt(9)      // DaHoanTien
                );
                list.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public int getMaChiTietByMaPhieu(String maPhieu) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT MaChiTiet FROM ChiTietMuonTra WHERE MaPhieu = ?", new String[]{maPhieu});
        if (cursor.moveToFirst()) {
            int maChiTiet = cursor.getInt(0);
            cursor.close();
            return maChiTiet;
        }
        cursor.close();
        return -1;
    }

    public boolean updateMuonTra(MuonTra muonTra) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MaThe", muonTra.maThe);
        values.put("NgayMuon", muonTra.ngayMuon);
        values.put("HanTra", muonTra.hanTra);

        int result = db.update("MuonTra", values, "MaPhieu = ?", new String[]{muonTra.maPhieu});
        return result > 0;
    }

    public boolean updateChiTiet(String maPhieu, String maSach, String ngayTra) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("MaSach", maSach);
        if (ngayTra != null && !ngayTra.isEmpty()) {
            values.put("NgayTra", ngayTra);
        }

        int result = db.update("ChiTietMuonTra", values, "MaPhieu = ?", new String[]{maPhieu});
        return result > 0;
    }

    public boolean updateTienCoc(int maChiTiet, double soTienCoc, int daHoanTien) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("SoTienCoc", soTienCoc);
        values.put("DaHoanTien", daHoanTien);

        int result = db.update("TienCoc", values, "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
        return result > 0;
    }

    public boolean deleteMuonTra(String maPhieu) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Lấy MaChiTiet
            Cursor cursor = db.rawQuery("SELECT MaChiTiet FROM ChiTietMuonTra WHERE MaPhieu = ?", new String[]{maPhieu});
            if (cursor.moveToFirst()) {
                int maChiTiet = cursor.getInt(0);
                db.delete("TienCoc", "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
                db.delete("ChiTietMuonTra", "MaPhieu = ?", new String[]{maPhieu});
            }
            cursor.close();

            db.delete("MuonTra", "MaPhieu = ?", new String[]{maPhieu});

            db.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            db.endTransaction();
        }
    }


}

