package com.example.thuvien;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class XuPhatQueryDB {
    private final SQLiteDatabase db;

    public XuPhatQueryDB(Context context) {
        LibraryDatabase helper = new LibraryDatabase(context);
        db = helper.getWritableDatabase();
    }

    public void addXuPhat(int maChiTiet, String lyDo, double soTien) {
        ContentValues values = new ContentValues();
        values.put("MaChiTiet", maChiTiet);
        values.put("LyDo", lyDo);
        values.put("SoTienPhat", soTien);
        db.insert("XuPhat", null, values);
    }

    public void updateXuPhat(int maPhat, String lyDo, double soTien) {
        ContentValues values = new ContentValues();
        values.put("LyDo", lyDo);
        values.put("SoTienPhat", soTien);
        db.update("XuPhat", values, "MaPhat=?", new String[]{String.valueOf(maPhat)});
    }

    public void deleteXuPhat(int maPhat) {
        db.delete("XuPhat", "MaPhat=?", new String[]{String.valueOf(maPhat)});
    }

    public List<XuPhat> getAllXuPhat() {
        List<XuPhat> list = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM XuPhat ORDER BY MaPhat DESC", null);
        while (cursor.moveToNext()) {
            list.add(new XuPhat(
                    cursor.getInt(0),
                    cursor.getInt(1),
                    cursor.getString(2),
                    cursor.getDouble(3),
                    cursor.getString(4)
            ));
        }
        cursor.close();
        return list;
    }
}

