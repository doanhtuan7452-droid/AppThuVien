package com.example.thuvien;

import static androidx.core.content.ContentProviderCompat.requireContext;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

//public class TaiKhoanFragment extends Fragment {
//
//    private LibraryDatabase dbHelper;
//    private SQLiteDatabase db;
//    private LinearLayout layoutThongTin;
//    private Button btnDangXuat;
//
//    public TaiKhoanFragment() {}
//
//    @Override
//    public View onCreateView(LayoutInflater inflater, ViewGroup container,
//                             Bundle savedInstanceState) {
//
//        View view = inflater.inflate(R.layout.fragment_taikhoan, container, false);
//        layoutThongTin = view.findViewById(R.id.layoutThongTin);
//        btnDangXuat = view.findViewById(R.id.btnDangXuat);
//        dbHelper = new LibraryDatabase(requireContext());
//        db = dbHelper.getReadableDatabase();
//
//        SharedPreferences prefs = requireContext().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
//        String role = prefs.getString("role", "guest");
//        String user = prefs.getString("user", null);
//
//        if ("student".equals(role) && user != null) {
//            loadStudentInfo(user); // user = MaThe
//        } else if ("admin".equals(role) && user != null) {
//            loadAdminInfo(user); // user = TenDangNhap
//        } else {
//            TextView tv = new TextView(requireContext());
//            tv.setText("Vui lòng đăng nhập để xem thông tin.");
//            tv.setTextSize(18);
//            layoutThongTin.addView(tv);
//        }
//
//        btnDangXuat.setOnClickListener(v -> performLogout());
//        if ("student".equals(role) && user != null) {
//            loadStudentInfo(user);
//            btnDangXuat.setVisibility(View.VISIBLE);
//        } else if ("admin".equals(role) && user != null) {
//            loadAdminInfo(user);
//            btnDangXuat.setVisibility(View.VISIBLE);
//        } else {
//            TextView tv = new TextView(requireContext());
//            tv.setTextSize(18);
//            layoutThongTin.addView(tv);
//            btnDangXuat.setVisibility(View.GONE);
//        }
//
//        return view;
//    }
//
//    private void loadStudentInfo(String maThe) {
//        Cursor cursor = db.rawQuery("SELECT * FROM TheThuVien WHERE MaThe = ?", new String[]{maThe});
//        if (cursor.moveToFirst()) {
//            addText("Họ tên: " + cursor.getString(cursor.getColumnIndexOrThrow("HoTen")));
//            addText("MSSV: " + cursor.getString(cursor.getColumnIndexOrThrow("MSSV")));
//            addText("Lớp: " + cursor.getString(cursor.getColumnIndexOrThrow("Lop")));
//            addText("Khoa: " + cursor.getString(cursor.getColumnIndexOrThrow("Khoa")));
//            addText("Email: " + cursor.getString(cursor.getColumnIndexOrThrow("Email")));
//            addText("SĐT: " + cursor.getString(cursor.getColumnIndexOrThrow("SoDienThoai")));
//            addText("Trạng thái: " + cursor.getString(cursor.getColumnIndexOrThrow("TrangThai")));
//        }
//        cursor.close();
//
//        // Tiền cọc và xử phạt
//        Cursor muonTraCursor = db.rawQuery(
//                "SELECT mt.MaPhieu, ct.MaChiTiet, ct.MaSach, ct.NgayTra, tc.SoTienCoc, xp.LyDo, xp.SoTienPhat, xp.NgayPhat " +
//                        "FROM MuonTra mt " +
//                        "JOIN ChiTietMuonTra ct ON mt.MaPhieu = ct.MaPhieu " +
//                        "LEFT JOIN TienCoc tc ON ct.MaChiTiet = tc.MaChiTiet " +
//                        "LEFT JOIN XuPhat xp ON ct.MaChiTiet = xp.MaChiTiet " +
//                        "WHERE mt.MaThe = ?",
//                new String[]{maThe});
//
//        while (muonTraCursor.moveToNext()) {
//            String chiTiet = "Mã phiếu: " + muonTraCursor.getString(0) +
//                    "\nMã sách: " + muonTraCursor.getString(2) +
//                    "\nNgày trả: " + muonTraCursor.getString(3);
//
//            String tienCoc = muonTraCursor.isNull(4) ? "Không có tiền cọc" : "Tiền cọc: " + muonTraCursor.getDouble(4);
//            String phat = muonTraCursor.isNull(5) ? "Không có xử phạt" :
//                    "Lý do: " + muonTraCursor.getString(5) +
//                            "\nPhạt: " + muonTraCursor.getDouble(6) +
//                            "\nNgày: " + muonTraCursor.getString(7);
//
//            addText("\n--- Chi tiết mượn ---\n" + chiTiet + "\n" + tienCoc + "\n" + phat);
//        }
//
//        muonTraCursor.close();
//    }
//
//    private void loadAdminInfo(String tenDangNhap) {
//        Cursor cursor = db.rawQuery("SELECT HoTen, VaiTro FROM Admin WHERE TenDangNhap = ?", new String[]{tenDangNhap});
//        if (cursor.moveToFirst()) {
//            addText("Tên đăng nhập: " + tenDangNhap);
//            addText("Họ tên: " + cursor.getString(0));
//            addText("Vai trò: " + cursor.getString(1));
//        } else {
//            addText("Không tìm thấy thông tin quản trị.");
//        }
//        cursor.close();
//    }
//
//    private void addText(String content) {
//        TextView tv = new TextView(requireContext());
//        tv.setText(content);
//        tv.setTextSize(16);
//        tv.setPadding(0, 12, 0, 12);
//        layoutThongTin.addView(tv);
//    }
//
//    private void performLogout() {
//        // Xóa SharedPreferences
//        SharedPreferences.Editor editor = requireContext().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE).edit();
//        editor.clear();
//        editor.apply();
//
//        // Xóa bảng Session nếu có
//        SQLiteDatabase writableDb = dbHelper.getWritableDatabase();
//        writableDb.execSQL("DELETE FROM Session");
//
//        Toast.makeText(requireContext(), "Đã đăng xuất", Toast.LENGTH_SHORT).show();
//
//        // Chuyển về HomeFragment
//        getParentFragmentManager().beginTransaction()
//                .replace(R.id.nav_host_fragment, new HomeFragment())
//                .commit();
//    }
//
//}
public class TaiKhoanFragment extends Fragment {

    private LibraryDatabase dbHelper;
    private SQLiteDatabase db;
    private LinearLayout layoutThongTin;
    private Button btnDangXuat;

    public TaiKhoanFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_taikhoan, container, false);
        layoutThongTin = view.findViewById(R.id.layoutThongTin);
        btnDangXuat = view.findViewById(R.id.btnDangXuat);
        dbHelper = new LibraryDatabase(requireContext());
        db = dbHelper.getReadableDatabase();

        SharedPreferences prefs = requireContext().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        String role = prefs.getString("role", "guest");
        String user = prefs.getString("user", null);

        if (user != null) {
            if ("student".equals(role)) {
                loadStudentInfo(user); // user = MaThe
            } else if ("admin".equals(role)) {
                loadAdminInfo(user); // user = TenDangNhap
            }
            btnDangXuat.setVisibility(View.VISIBLE);
        } else {
            TextView tv = new TextView(requireContext());
            tv.setText("Vui lòng đăng nhập để xem thông tin.");
            tv.setTextSize(18);
            layoutThongTin.addView(tv);
            btnDangXuat.setVisibility(View.GONE);
        }

        btnDangXuat.setOnClickListener(v -> performLogout());

        return view;
    }

    private void loadStudentInfo(String maThe) {
        Cursor cursor = db.rawQuery("SELECT * FROM TheThuVien WHERE MaThe = ?", new String[]{maThe});
        if (cursor.moveToFirst()) {
            addText("Họ tên: " + cursor.getString(cursor.getColumnIndexOrThrow("HoTen")));
            addText("MSSV: " + cursor.getString(cursor.getColumnIndexOrThrow("MSSV")));
            addText("Lớp: " + cursor.getString(cursor.getColumnIndexOrThrow("Lop")));
            addText("Khoa: " + cursor.getString(cursor.getColumnIndexOrThrow("Khoa")));
            addText("Email: " + cursor.getString(cursor.getColumnIndexOrThrow("Email")));
            addText("SĐT: " + cursor.getString(cursor.getColumnIndexOrThrow("SoDienThoai")));
            addText("Trạng thái: " + cursor.getString(cursor.getColumnIndexOrThrow("TrangThai")));
        }
        cursor.close();

        // Thêm thông tin chi tiết mượn-trả, cọc, xử phạt
        Cursor muonTraCursor = db.rawQuery(
                "SELECT mt.MaPhieu, ct.MaChiTiet, ct.MaSach, ct.NgayTra, tc.SoTienCoc, xp.LyDo, xp.SoTienPhat, xp.NgayPhat " +
                        "FROM MuonTra mt " +
                        "JOIN ChiTietMuonTra ct ON mt.MaPhieu = ct.MaPhieu " +
                        "LEFT JOIN TienCoc tc ON ct.MaChiTiet = tc.MaChiTiet " +
                        "LEFT JOIN XuPhat xp ON ct.MaChiTiet = xp.MaChiTiet " +
                        "WHERE mt.MaThe = ?",
                new String[]{maThe});

        while (muonTraCursor.moveToNext()) {
            String chiTiet = "Mã phiếu: " + muonTraCursor.getString(0) +
                    "\nMã sách: " + muonTraCursor.getString(2) +
                    "\nNgày trả: " + muonTraCursor.getString(3);

            String tienCoc = muonTraCursor.isNull(4) ? "Không có tiền cọc" : "Tiền cọc: " + muonTraCursor.getDouble(4);
            String phat = muonTraCursor.isNull(5) ? "Không có xử phạt" :
                    "Lý do: " + muonTraCursor.getString(5) +
                            "\nPhạt: " + muonTraCursor.getDouble(6) +
                            "\nNgày: " + muonTraCursor.getString(7);

            addText("\n--- Chi tiết mượn ---\n" + chiTiet + "\n" + tienCoc + "\n" + phat);
        }

        muonTraCursor.close();
    }

    private void loadAdminInfo(String tenDangNhap) {
        Cursor cursor = db.rawQuery("SELECT HoTen, VaiTro FROM Admin WHERE TenDangNhap = ?", new String[]{tenDangNhap});
        if (cursor.moveToFirst()) {
            addText("Tên đăng nhập: " + tenDangNhap);
            addText("Họ tên: " + cursor.getString(0));
            addText("Vai trò: " + cursor.getString(1));
        } else {
            addText("Không tìm thấy thông tin quản trị.");
        }
        cursor.close();
    }

    private void addText(String content) {
        TextView tv = new TextView(requireContext());
        tv.setText(content);
        tv.setTextSize(16);
        tv.setPadding(0, 12, 0, 12);
        layoutThongTin.addView(tv);
    }

    private void performLogout() {
        // Xóa SharedPreferences
        SharedPreferences.Editor editor = requireContext().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE).edit();
        editor.clear();
        editor.apply();

        // Xóa bảng Session nếu có
        SQLiteDatabase writableDb = dbHelper.getWritableDatabase();
        writableDb.execSQL("DELETE FROM Session");

        Toast.makeText(requireContext(), "Đã đăng xuất", Toast.LENGTH_SHORT).show();

        // Chuyển về HomeFragment
        getParentFragmentManager().beginTransaction()
                .replace(R.id.nav_host_fragment, new HomeFragment())
                .commit();
    }
}
