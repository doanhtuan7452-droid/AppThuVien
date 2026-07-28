package com.example.thuvien.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class LibraryDatabase extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "LibraryDB.db";
    public static final int DATABASE_VERSION = 13; // Tăng version để onUpgrade được gọi

    public LibraryDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        // Performance indexes for the most common join/filter columns.
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_chitiet_maphieu ON ChiTietMuonTra(MaPhieu)");
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_chitiet_masach ON ChiTietMuonTra(MaSach)");
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_tiencoc_machitiet ON TienCoc(MaChiTiet)");
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_xuphat_machitiet ON XuPhat(MaChiTiet)");
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_muontra_mathe ON MuonTra(MaThe)");
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // 1. TheThuVien
        db.execSQL("CREATE TABLE TheThuVien (" +
                "MaThe TEXT PRIMARY KEY," +
                "MSSV TEXT UNIQUE NOT NULL," +
                "HoTen TEXT NOT NULL," +
                "Email TEXT," +
                "SoDienThoai TEXT," +
                "Lop TEXT," +
                "Khoa TEXT," +
                "NgayTaoThe DATE DEFAULT (DATE('now'))," +
                "TrangThai TEXT CHECK (TrangThai IN ('Hoat dong', 'Khoa')) DEFAULT 'Hoat dong'" +
                ");");

        // 2. TacGia
        db.execSQL("CREATE TABLE TacGia (" +
                "MaTacGia TEXT PRIMARY KEY," +
                "TenTacGia TEXT NOT NULL," +
                "QuocTich TEXT," +
                "NgaySinh DATE" +
                ");");

        // 3. TuaSach
        db.execSQL("CREATE TABLE TuaSach (" +
                "MaTua TEXT PRIMARY KEY," +
                "TieuDe TEXT NOT NULL," +
                "NhaXuatBan TEXT," +
                "NamXuatBan INTEGER," +
                "MoTa TEXT," +
                "NgonNgu TEXT," +
                "SoTrang INTEGER," +
                "HinhAnh TEXT" +
                ");");

        // 4. TuaSach_TacGia
        db.execSQL("CREATE TABLE TuaSach_TacGia (" +
                "MaTua TEXT NOT NULL," +
                "MaTacGia TEXT NOT NULL," +
                "PRIMARY KEY (MaTua, MaTacGia)," +
                "FOREIGN KEY (MaTua) REFERENCES TuaSach(MaTua)," +
                "FOREIGN KEY (MaTacGia) REFERENCES TacGia(MaTacGia)" +
                ");");

        // 5. Sach
        db.execSQL("CREATE TABLE Sach (" +
                "MaSach TEXT PRIMARY KEY," +
                "MaTua TEXT NOT NULL," +
                "TrangThai TEXT CHECK (TrangThai IN ('Co san', 'Dang muon', 'Mat')) DEFAULT 'Co san'," +
                "ViTri TEXT," +
                "GhiChu TEXT," +
                "NgayNhap DATE DEFAULT (DATE('now'))," +
                "DonGia REAL," +
                "FOREIGN KEY (MaTua) REFERENCES TuaSach(MaTua)" +
                ");");

        // 6. MuonTra
        db.execSQL("CREATE TABLE MuonTra (" +
                "MaPhieu TEXT PRIMARY KEY," +
                "MaThe TEXT NOT NULL," +
                "NgayMuon DATE NOT NULL," +
                "HanTra DATE NOT NULL," +
                "FOREIGN KEY (MaThe) REFERENCES TheThuVien(MaThe)" +
                ");");

        // 7. ChiTietMuonTra
        db.execSQL("CREATE TABLE ChiTietMuonTra (" +
                "MaChiTiet INTEGER PRIMARY KEY AUTOINCREMENT," +
                "MaPhieu TEXT NOT NULL," +
                "MaSach TEXT NOT NULL," +
                "NgayTra DATE," +
                "FOREIGN KEY (MaPhieu) REFERENCES MuonTra(MaPhieu)," +
                "FOREIGN KEY (MaSach) REFERENCES Sach(MaSach)" +
                ");");

        // 8. TienCoc
        db.execSQL("CREATE TABLE TienCoc (" +
                "MaCoc INTEGER PRIMARY KEY AUTOINCREMENT," +
                "MaChiTiet INTEGER NOT NULL," +
                "SoTienCoc REAL NOT NULL," +
                "NgayDatCoc DATE DEFAULT (DATE('now'))," +
                "DaHoanTien INTEGER DEFAULT 0," +
                "FOREIGN KEY (MaChiTiet) REFERENCES ChiTietMuonTra(MaChiTiet)" +
                ");");

        // 9. XuPhat
        db.execSQL("CREATE TABLE XuPhat (" +
                "MaPhat INTEGER PRIMARY KEY AUTOINCREMENT," +
                "MaChiTiet INTEGER NOT NULL," +
                "LyDo TEXT NOT NULL," +
                "SoTienPhat REAL NOT NULL," +
                "NgayPhat DATE DEFAULT (DATE('now'))," +
                "FOREIGN KEY (MaChiTiet) REFERENCES ChiTietMuonTra(MaChiTiet)" +
                ");");

        // 10. ThongBao
        db.execSQL("CREATE TABLE ThongBao (" +
                "MaThongBao INTEGER PRIMARY KEY AUTOINCREMENT," +
                "TieuDe TEXT NOT NULL," +
                "NoiDung TEXT NOT NULL," +
                "NgayThongBao DATE DEFAULT (DATE('now'))" +
                ");");

        // 11. ThongBaoCaNhan
        db.execSQL("CREATE TABLE ThongBaoCaNhan (" +
                "MaThongBaoCaNhan INTEGER PRIMARY KEY AUTOINCREMENT," +
                "MaThe TEXT NOT NULL," +
                "MaPhieu TEXT NOT NULL," +
                "NoiDung TEXT NOT NULL," +
                "DaDoc INTEGER DEFAULT 0," +
                "FOREIGN KEY (MaThe) REFERENCES TheThuVien(MaThe)," +
                "FOREIGN KEY (MaPhieu) REFERENCES MuonTra(MaPhieu)" +
                ");");

        // 12. Admin
        db.execSQL("CREATE TABLE Admin (" +
                "TenDangNhap TEXT PRIMARY KEY," +
                "MatKhau TEXT NOT NULL," +
                "HoTen TEXT," +
                "VaiTro TEXT DEFAULT 'ThuThu'" +
                ");");

        // Thêm tài khoản admin mặc định
        db.execSQL("INSERT INTO Admin (TenDangNhap, MatKhau, HoTen, VaiTro) " +
                "VALUES ('admin', 'admin123', 'Quản trị viên', 'Admin');");

        // 13. Session
        db.execSQL("CREATE TABLE Session (" +
                "TenDangNhap TEXT" +
                ");");

        // 14. LichSuHoatDong
        db.execSQL("CREATE TABLE LichSuHoatDong (" +
                "MaHoatDong INTEGER PRIMARY KEY AUTOINCREMENT," +
                "TenDangNhap TEXT," +
                "Bang TEXT," +
                "LoaiHanhDong TEXT," +
                "NoiDung TEXT," +
                "ThoiGian DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (TenDangNhap) REFERENCES Admin(TenDangNhap)" +
                ");");

        // 15. Sach_TacGia
        db.execSQL("CREATE TABLE Sach_TacGia (" +
                "MaSach TEXT,"+
                "MaTacGia TEXT,"+
                "PRIMARY KEY (MaSach, MaTacGia),"+
                "FOREIGN KEY (MaSach) REFERENCES Sach(MaSach),"+
                "FOREIGN KEY (MaTacGia) REFERENCES TacGia(MaTacGia)"+
                ");");

        // Các triggers không thay đổi
//        db.execSQL("CREATE TRIGGER trg_log_insert_sach AFTER INSERT ON Sach " +
//                "BEGIN " +
//                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
//                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'Sach', 'Them', 'Them sach: MaSach=' || NEW.MaSach); END;");
//
//        db.execSQL("CREATE TRIGGER trg_log_update_sach AFTER UPDATE ON Sach " +
//                "BEGIN " +
//                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
//                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'Sach', 'Sua', 'Cap nhat sach: MaSach=' || NEW.MaSach); END;");
//
//        db.execSQL("CREATE TRIGGER trg_log_delete_sach AFTER DELETE ON Sach " +
//                "BEGIN " +
//                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
//                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'Sach', 'Xoa', 'Xoa sach: MaSach=' || OLD.MaSach); END;");

        db.execSQL("CREATE TRIGGER trg_log_insert_sach AFTER INSERT ON Sach " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'Sach', 'Thêm', 'Thêm sách: MaSach=' || NEW.MaSach); END;");
        db.execSQL("CREATE TRIGGER trg_log_update_sach AFTER UPDATE ON Sach " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'Sach', 'Sửa', 'Cập nhật sách: MaSach=' || NEW.MaSach); END;");
        db.execSQL("CREATE TRIGGER trg_log_delete_sach AFTER DELETE ON Sach " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'Sach', 'Xóa', 'Xóa sách: MaSach=' || OLD.MaSach); END;");

        db.execSQL("CREATE TRIGGER trg_log_insert_thethuvien AFTER INSERT ON TheThuVien " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TheThuVien', 'Thêm', 'Thêm thẻ: MaThe=' || NEW.MaThe || ', MSSV=' || NEW.MSSV); END;");
        db.execSQL("CREATE TRIGGER trg_log_update_thethuvien AFTER UPDATE ON TheThuVien " +
                "WHEN OLD.HoTen != NEW.HoTen OR OLD.Email != NEW.Email OR OLD.SoDienThoai != NEW.SoDienThoai " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TheThuVien', 'Sửa', 'Cập nhật thẻ: MaThe=' || NEW.MaThe); END;");
        db.execSQL("CREATE TRIGGER trg_log_khoa_thethuvien AFTER UPDATE ON TheThuVien " +
                "WHEN OLD.TrangThai != NEW.TrangThai " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TheThuVien', 'Khóa/Mở', 'Thay đổi trạng thái: MaThe=' || NEW.MaThe || ', Trạng thái mới=' || NEW.TrangThai); END;");

        db.execSQL("CREATE TRIGGER trg_log_insert_tacgia AFTER INSERT ON TacGia " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TacGia', 'Thêm', 'Thêm tác giả: MaTacGia=' || NEW.MaTacGia); END;");

        db.execSQL("CREATE TRIGGER trg_log_update_tacgia AFTER UPDATE ON TacGia " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TacGia', 'Sửa', 'Cập nhật tác giả: MaTacGia=' || NEW.MaTacGia); END;");

        db.execSQL("CREATE TRIGGER trg_log_delete_tacgia AFTER DELETE ON TacGia " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TacGia', 'Xóa', 'Xóa tác giả: MaTacGia=' || OLD.MaTacGia); END;");

        db.execSQL("CREATE TRIGGER trg_log_insert_tuasach AFTER INSERT ON TuaSach " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TuaSach', 'Thêm', 'Thêm tựa sách: MaTua=' || NEW.MaTua); END;");

        db.execSQL("CREATE TRIGGER trg_log_update_tuasach AFTER UPDATE ON TuaSach " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TuaSach', 'Sửa', 'Cập nhật tựa sách: MaTua=' || NEW.MaTua); END;");

        db.execSQL("CREATE TRIGGER trg_log_delete_tuasach AFTER DELETE ON TuaSach " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'TuaSach', 'Xóa', 'Xóa tựa sách: MaTua=' || OLD.MaTua); END;");

        db.execSQL("CREATE TRIGGER trg_log_insert_muontra AFTER INSERT ON MuonTra " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'MuonTra', 'Thêm', 'Thêm phiếu mượn: MaPhieu=' || NEW.MaPhieu); END;");

        db.execSQL("CREATE TRIGGER trg_log_update_muontra AFTER UPDATE ON MuonTra " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'MuonTra', 'Sửa', 'Cập nhật phiếu mượn: MaPhieu=' || NEW.MaPhieu); END;");

        db.execSQL("CREATE TRIGGER trg_log_delete_muontra AFTER DELETE ON MuonTra " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'MuonTra', 'Xóa', 'Xóa phiếu mượn: MaPhieu=' || OLD.MaPhieu); END;");

        db.execSQL("CREATE TRIGGER trg_log_insert_xuphat AFTER INSERT ON XuPhat " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'XuPhat', 'Thêm', 'Thêm xử phạt: MaPhat=' || NEW.MaPhat); END;");

        db.execSQL("CREATE TRIGGER trg_log_update_xuphat AFTER UPDATE ON XuPhat " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'XuPhat', 'Sửa', 'Cập nhật xử phạt: MaPhat=' || NEW.MaPhat); END;");

        db.execSQL("CREATE TRIGGER trg_log_delete_xuphat AFTER DELETE ON XuPhat " +
                "BEGIN " +
                "INSERT INTO LichSuHoatDong (TenDangNhap, Bang, LoaiHanhDong, NoiDung) " +
                "VALUES ((SELECT TenDangNhap FROM Session LIMIT 1), 'XuPhat', 'Xóa', 'Xóa xử phạt: MaPhat=' || OLD.MaPhat); END;");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("PRAGMA foreign_keys=OFF");
        db.beginTransaction();
        try {

            db.execSQL("DROP TABLE IF EXISTS XuPhat");
            db.execSQL("DROP TABLE IF EXISTS TienCoc");
            db.execSQL("DROP TABLE IF EXISTS ChiTietMuonTra");
            db.execSQL("DROP TABLE IF EXISTS ThongBaoCaNhan");
            db.execSQL("DROP TABLE IF EXISTS Sach_TacGia");
            db.execSQL("DROP TABLE IF EXISTS TuaSach_TacGia");
            db.execSQL("DROP TABLE IF EXISTS MuonTra");
            db.execSQL("DROP TABLE IF EXISTS Sach");
            db.execSQL("DROP TABLE IF EXISTS TuaSach");
            db.execSQL("DROP TABLE IF EXISTS TacGia");
            db.execSQL("DROP TABLE IF EXISTS TheThuVien");
            db.execSQL("DROP TABLE IF EXISTS ThongBao");
            db.execSQL("DROP TABLE IF EXISTS Session");
            db.execSQL("DROP TABLE IF EXISTS LichSuHoatDong");
            db.execSQL("DROP TABLE IF EXISTS Admin");

            onCreate(db);
            db.setTransactionSuccessful();
        } finally {
            if (db.inTransaction()) {
                db.endTransaction();
            }
            db.execSQL("PRAGMA foreign_keys=ON");
        }
    }
}