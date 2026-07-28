package com.example.thuvien.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuvien.repository.BaseRepositoryTemplate;
import com.example.thuvien.interfaces.LoanRepository;
import com.example.thuvien.models.MuonTra;
import com.example.thuvien.models.MuonTraFull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

// DESIGN PATTERN: Repository
// Purpose: Encapsulate data-access logic behind repository contracts.
// Used in: MuonTraQueryDB.java
// Benefit: Keeps persistence details out of UI components and supports safer substitutions.
public class MuonTraQueryDB extends BaseRepositoryTemplate implements LoanRepository {

    private static final String CARD_STATUS_ACTIVE = "Hoat dong";
    private static final String BOOK_STATUS_AVAILABLE = "Co san";
    private static final String BOOK_STATUS_BORROWED = "Dang muon";
    private static final String BOOK_STATUS_LOST = "Mat";
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    public MuonTraQueryDB(Context context) {
        super(context);
    }

    public boolean insertMuonTra(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien) {
        if (muonTra == null || isBlank(muonTra.maPhieu) || isBlank(muonTra.maThe) || isBlank(muonTra.ngayMuon) || isBlank(muonTra.hanTra) || isBlank(maSach) || soTienCoc < 0) return false;
        String normalizedNgayTra = normalizeDateValue(ngayTra);
        if (!isValidDate(muonTra.ngayMuon) || !isValidDate(muonTra.hanTra) || (normalizedNgayTra != null && !isValidDate(normalizedNgayTra)) || (normalizedNgayTra != null && isBeforeDate(normalizedNgayTra, muonTra.ngayMuon))) return false;

        return executeTransaction(db -> {
            try {
                if (existsById(db, "MuonTra", "MaPhieu", muonTra.maPhieu.trim())) return false;
                if (!isCardActive(db, muonTra.maThe.trim())) return false;
                if (!isBookExistsAndNotLost(db, maSach.trim())) return false;
                if (hasActiveBorrowForBook(db, maSach.trim(), -1)) return false;

                ContentValues valuesMT = new ContentValues();
                valuesMT.put("MaPhieu", muonTra.maPhieu.trim());
                valuesMT.put("MaThe", muonTra.maThe.trim());
                valuesMT.put("NgayMuon", muonTra.ngayMuon.trim());
                valuesMT.put("HanTra", muonTra.hanTra.trim());
                if (db.insert("MuonTra", null, valuesMT) == -1) return false;

                ContentValues valuesCT = new ContentValues();
                valuesCT.put("MaPhieu", muonTra.maPhieu.trim());
                valuesCT.put("MaSach", maSach.trim());
                if (normalizedNgayTra == null) valuesCT.putNull("NgayTra");
                else valuesCT.put("NgayTra", normalizedNgayTra);
                long maChiTietID = db.insert("ChiTietMuonTra", null, valuesCT);
                if (maChiTietID == -1) return false;

                ContentValues valuesCoc = new ContentValues();
                valuesCoc.put("MaChiTiet", (int) maChiTietID);
                valuesCoc.put("SoTienCoc", soTienCoc);
                valuesCoc.put("DaHoanTien", daHoanTien == 1 ? 1 : 0);
                if (db.insert("TienCoc", null, valuesCoc) == -1) return false;

                recalculateBookStatus(db, maSach.trim());
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public List<MuonTraFull> getAllMuonTraFull() {
        return executeRead(db -> {
            List<MuonTraFull> list = new ArrayList<>();
            String query = "SELECT mt.MaPhieu, mt.MaThe, mt.NgayMuon, mt.HanTra, ct.MaChiTiet, ct.MaSach, ct.NgayTra, tc.MaCoc, tc.SoTienCoc, tc.DaHoanTien " +
                    "FROM MuonTra mt JOIN ChiTietMuonTra ct ON mt.MaPhieu = ct.MaPhieu LEFT JOIN TienCoc tc ON ct.MaChiTiet = tc.MaChiTiet ORDER BY mt.NgayMuon DESC, mt.MaPhieu DESC";
            try (Cursor cursor = db.rawQuery(query, null)) {
                while (cursor.moveToNext()) {
                    list.add(new MuonTraFull(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getInt(4),
                            cursor.getString(5), cursor.getString(6), cursor.isNull(7) ? 0 : cursor.getInt(7), cursor.isNull(8) ? 0 : cursor.getDouble(8), cursor.isNull(9) ? 0 : cursor.getInt(9)));
                }
            }
            return list;
        });
    }

    public int getMaChiTietByMaPhieu(String maPhieu) {
        if (isBlank(maPhieu)) return -1;
        return executeRead(db -> {
            try (Cursor cursor = db.rawQuery("SELECT MaChiTiet FROM ChiTietMuonTra WHERE MaPhieu = ? LIMIT 1", new String[]{maPhieu.trim()})) {
                if (cursor.moveToFirst()) return cursor.getInt(0);
                return -1;
            }
        });
    }

    public boolean updateMuonTraRecord(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien) {
        if (muonTra == null || isBlank(muonTra.maPhieu) || isBlank(muonTra.maThe) || isBlank(muonTra.ngayMuon) || isBlank(muonTra.hanTra) || isBlank(maSach) || soTienCoc < 0) return false;
        String normalizedNgayTra = normalizeDateValue(ngayTra);
        if (!isValidDate(muonTra.ngayMuon) || !isValidDate(muonTra.hanTra) || (normalizedNgayTra != null && !isValidDate(normalizedNgayTra)) || (normalizedNgayTra != null && isBeforeDate(normalizedNgayTra, muonTra.ngayMuon))) return false;

        return executeTransaction(db -> {
            try {
                int maChiTiet;
                String oldMaSach;
                try (Cursor detailCursor = db.rawQuery("SELECT MaChiTiet, MaSach FROM ChiTietMuonTra WHERE MaPhieu = ? LIMIT 1", new String[]{muonTra.maPhieu.trim()})) {
                    if (!detailCursor.moveToFirst()) return false;
                    maChiTiet = detailCursor.getInt(0);
                    oldMaSach = detailCursor.getString(1);
                }

                if (!isCardActive(db, muonTra.maThe.trim())) return false;
                if (!isBookExistsAndNotLost(db, maSach.trim())) return false;
                if (normalizedNgayTra == null && hasActiveBorrowForBook(db, maSach.trim(), maChiTiet)) return false;

                ContentValues valuesMuonTra = new ContentValues();
                valuesMuonTra.put("MaThe", muonTra.maThe.trim());
                valuesMuonTra.put("NgayMuon", muonTra.ngayMuon.trim());
                valuesMuonTra.put("HanTra", muonTra.hanTra.trim());
                if (db.update("MuonTra", valuesMuonTra, "MaPhieu = ?", new String[]{muonTra.maPhieu.trim()}) <= 0) return false;

                ContentValues valuesChiTiet = new ContentValues();
                valuesChiTiet.put("MaSach", maSach.trim());
                if (normalizedNgayTra == null) valuesChiTiet.putNull("NgayTra");
                else valuesChiTiet.put("NgayTra", normalizedNgayTra);
                if (db.update("ChiTietMuonTra", valuesChiTiet, "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)}) <= 0) return false;

                ContentValues valuesCoc = new ContentValues();
                valuesCoc.put("SoTienCoc", soTienCoc);
                valuesCoc.put("DaHoanTien", daHoanTien == 1 ? 1 : 0);
                int updateRows = db.update("TienCoc", valuesCoc, "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
                if (updateRows <= 0) {
                    valuesCoc.put("MaChiTiet", maChiTiet);
                    if (db.insert("TienCoc", null, valuesCoc) == -1) return false;
                }

                recalculateBookStatus(db, oldMaSach);
                if (!oldMaSach.equals(maSach.trim())) recalculateBookStatus(db, maSach.trim());

                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public boolean updateMuonTra(MuonTra muonTra) {
        if (muonTra == null || isBlank(muonTra.maPhieu) || isBlank(muonTra.maThe) || isBlank(muonTra.hanTra)) return false;
        return executeWrite(db -> {
            if (!isCardActive(db, muonTra.maThe.trim())) return false;
            ContentValues values = new ContentValues();
            values.put("MaThe", muonTra.maThe.trim());
            values.put("NgayMuon", muonTra.ngayMuon == null ? null : muonTra.ngayMuon.trim());
            values.put("HanTra", muonTra.hanTra.trim());
            return db.update("MuonTra", values, "MaPhieu = ?", new String[]{muonTra.maPhieu.trim()}) > 0;
        });
    }

    public boolean updateChiTiet(String maPhieu, String maSach, String ngayTra) {
        if (isBlank(maPhieu) || isBlank(maSach)) return false;
        String normalizedNgayTra = normalizeDateValue(ngayTra);
        if (normalizedNgayTra != null && !isValidDate(normalizedNgayTra)) return false;

        return executeWrite(db -> {
            int maChiTiet;
            String oldMaSach;
            try (Cursor cursor = db.rawQuery("SELECT MaChiTiet, MaSach FROM ChiTietMuonTra WHERE MaPhieu = ? LIMIT 1", new String[]{maPhieu.trim()})) {
                if (!cursor.moveToFirst()) return false;
                maChiTiet = cursor.getInt(0);
                oldMaSach = cursor.getString(1);
            }

            if (!isBookExistsAndNotLost(db, maSach.trim())) return false;
            if (normalizedNgayTra == null && hasActiveBorrowForBook(db, maSach.trim(), maChiTiet)) return false;

            ContentValues values = new ContentValues();
            values.put("MaSach", maSach.trim());
            if (normalizedNgayTra == null) values.putNull("NgayTra");
            else values.put("NgayTra", normalizedNgayTra);

            int result = db.update("ChiTietMuonTra", values, "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
            if (result > 0) {
                recalculateBookStatus(db, oldMaSach);
                if (!oldMaSach.equals(maSach.trim())) recalculateBookStatus(db, maSach.trim());
            }
            return result > 0;
        });
    }

    public boolean updateTienCoc(int maChiTiet, double soTienCoc, int daHoanTien) {
        if (maChiTiet <= 0 || soTienCoc < 0) return false;
        return executeWrite(db -> {
            ContentValues values = new ContentValues();
            values.put("SoTienCoc", soTienCoc);
            values.put("DaHoanTien", daHoanTien == 1 ? 1 : 0);
            int result = db.update("TienCoc", values, "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
            if (result > 0) return true;
            values.put("MaChiTiet", maChiTiet);
            return db.insert("TienCoc", null, values) != -1;
        });
    }

    public boolean deleteMuonTra(String maPhieu) {
        if (isBlank(maPhieu)) return false;
        return executeTransaction(db -> {
            try {
                List<Integer> chiTietIds = new ArrayList<>();
                Set<String> affectedBooks = new HashSet<>();
                try (Cursor cursor = db.rawQuery("SELECT MaChiTiet, MaSach FROM ChiTietMuonTra WHERE MaPhieu = ?", new String[]{maPhieu.trim()})) {
                    while (cursor.moveToNext()) {
                        chiTietIds.add(cursor.getInt(0));
                        affectedBooks.add(cursor.getString(1));
                    }
                }

                for (Integer maChiTiet : chiTietIds) {
                    db.delete("XuPhat", "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
                    db.delete("TienCoc", "MaChiTiet = ?", new String[]{String.valueOf(maChiTiet)});
                }

                db.delete("ChiTietMuonTra", "MaPhieu = ?", new String[]{maPhieu.trim()});
                int mtRows = db.delete("MuonTra", "MaPhieu = ?", new String[]{maPhieu.trim()});

                for (String bookId : affectedBooks) {
                    recalculateBookStatus(db, bookId);
                }
                return mtRows > 0;
            } catch (Exception e) {
                return false;
            }
        });
    }

    private void recalculateBookStatus(SQLiteDatabase db, String maSach) {
        if (isBlank(maSach)) return;
        try (Cursor statusCursor = db.rawQuery("SELECT TrangThai FROM Sach WHERE MaSach = ?", new String[]{maSach.trim()})) {
            if (!statusCursor.moveToFirst()) return;
            if (BOOK_STATUS_LOST.equals(statusCursor.getString(0))) return;
        }
        boolean hasActiveBorrow = hasActiveBorrowForBook(db, maSach.trim(), -1);
        ContentValues values = new ContentValues();
        values.put("TrangThai", hasActiveBorrow ? BOOK_STATUS_BORROWED : BOOK_STATUS_AVAILABLE);
        db.update("Sach", values, "MaSach = ?", new String[]{maSach.trim()});
    }

    private boolean hasActiveBorrowForBook(SQLiteDatabase db, String maSach, int excludeMaChiTiet) {
        String sql = "SELECT 1 FROM ChiTietMuonTra WHERE MaSach = ? AND NgayTra IS NULL";
        List<String> args = new ArrayList<>();
        args.add(maSach);
        if (excludeMaChiTiet > 0) {
            sql += " AND MaChiTiet != ?";
            args.add(String.valueOf(excludeMaChiTiet));
        }
        sql += " LIMIT 1";
        try (Cursor cursor = db.rawQuery(sql, args.toArray(new String[0]))) {
            return cursor.moveToFirst();
        }
    }

    private boolean isBookExistsAndNotLost(SQLiteDatabase db, String maSach) {
        try (Cursor cursor = db.rawQuery("SELECT TrangThai FROM Sach WHERE MaSach = ?", new String[]{maSach})) {
            if (!cursor.moveToFirst()) return false;
            return !BOOK_STATUS_LOST.equals(cursor.getString(0));
        }
    }

    private boolean isCardActive(SQLiteDatabase db, String maThe) {
        try (Cursor cursor = db.rawQuery("SELECT 1 FROM TheThuVien WHERE MaThe = ? AND TrangThai = ?", new String[]{maThe, CARD_STATUS_ACTIVE})) {
            return cursor.moveToFirst();
        }
    }

    private boolean existsById(SQLiteDatabase db, String table, String idColumn, String idValue) {
        try (Cursor cursor = db.rawQuery("SELECT 1 FROM " + table + " WHERE " + idColumn + " = ? LIMIT 1", new String[]{idValue})) {
            return cursor.moveToFirst();
        }
    }

    private boolean isValidDate(String date) {
        if (isBlank(date)) return false;
        SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT, Locale.US);
        format.setLenient(false);
        try {
            return format.parse(date.trim()) != null;
        } catch (ParseException e) {
            return false;
        }
    }

    private boolean isBeforeDate(String firstDate, String secondDate) {
        SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT, Locale.US);
        format.setLenient(false);
        try {
            Date first = format.parse(firstDate.trim());
            Date second = format.parse(secondDate.trim());
            return first != null && second != null && first.before(second);
        } catch (ParseException e) {
            return false;
        }
    }

    private String normalizeDateValue(String value) {
        return isBlank(value) ? null : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}


