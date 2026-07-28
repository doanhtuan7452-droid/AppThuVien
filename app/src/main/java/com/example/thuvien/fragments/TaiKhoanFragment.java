package com.example.thuvien.fragments;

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

import com.example.thuvien.database.LibraryDatabase;
import com.example.thuvien.database.LibraryDatabaseProvider;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.session.SessionObserver;
import com.example.thuvien.session.SessionUser;

public class TaiKhoanFragment extends Fragment {

    private LibraryDatabase dbHelper;
    private SQLiteDatabase db;
    private LinearLayout layoutThongTin;
    private Button btnDangXuat;

    private final SessionObserver sessionObserver = sessionUser -> {
        if (isAdded()) {
            renderCurrentUser();
        }
    };

    public TaiKhoanFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_taikhoan, container, false);

        layoutThongTin = view.findViewById(R.id.layoutThongTin);
        btnDangXuat = view.findViewById(R.id.btnDangXuat);
        dbHelper = LibraryDatabaseProvider.getInstance(requireContext());
        db = dbHelper.getReadableDatabase();

        SessionManager.registerObserver(sessionObserver);

        renderCurrentUser();
        btnDangXuat.setOnClickListener(v -> performLogout());

        return view;
    }

    private void renderCurrentUser() {
        clearDynamicInfoViews();

        SessionUser sessionUser = SessionManager.getCurrentUser(requireContext());
        if (!sessionUser.isLoggedIn()) {
            addText("Vui long dang nhap de xem thong tin.");
            btnDangXuat.setVisibility(View.GONE);
            return;
        }

        if (sessionUser.isStudent()) {
            loadStudentInfo(sessionUser.getUser());
            btnDangXuat.setVisibility(View.VISIBLE);
            return;
        }

        if (sessionUser.isAdmin()) {
            loadAdminInfo(sessionUser.getUser());
            btnDangXuat.setVisibility(View.VISIBLE);
            return;
        }

        addText("Khong xac dinh duoc vai tro tai khoan.");
        btnDangXuat.setVisibility(View.VISIBLE);
    }

    private void loadStudentInfo(String maThe) {
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT HoTen, MSSV, Lop, Khoa, Email, SoDienThoai, TrangThai FROM TheThuVien WHERE MaThe = ?",
                    new String[]{maThe});
            if (cursor.moveToFirst()) {
                addText("Ho ten: " + safeText(cursor.getString(0)));
                addText("MSSV: " + safeText(cursor.getString(1)));
                addText("Lop: " + safeText(cursor.getString(2)));
                addText("Khoa: " + safeText(cursor.getString(3)));
                addText("Email: " + safeText(cursor.getString(4)));
                addText("SDT: " + safeText(cursor.getString(5)));
                addText("Trang thai: " + safeText(cursor.getString(6)));
            } else {
                addText("Khong tim thay thong tin the thu vien.");
                return;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        Cursor muonTraCursor = null;
        try {
            muonTraCursor = db.rawQuery(
                    "SELECT mt.MaPhieu, ct.MaSach, ct.NgayTra, tc.SoTienCoc, xp.LyDo, xp.SoTienPhat, xp.NgayPhat " +
                            "FROM MuonTra mt " +
                            "JOIN ChiTietMuonTra ct ON mt.MaPhieu = ct.MaPhieu " +
                            "LEFT JOIN TienCoc tc ON ct.MaChiTiet = tc.MaChiTiet " +
                            "LEFT JOIN XuPhat xp ON ct.MaChiTiet = xp.MaChiTiet " +
                            "WHERE mt.MaThe = ? " +
                            "ORDER BY mt.NgayMuon DESC",
                    new String[]{maThe});

            while (muonTraCursor.moveToNext()) {
                String chiTiet = "Ma phieu: " + safeText(muonTraCursor.getString(0))
                        + "\nMa sach: " + safeText(muonTraCursor.getString(1))
                        + "\nNgay tra: " + safeText(muonTraCursor.getString(2));

                String tienCoc = muonTraCursor.isNull(3)
                        ? "Khong co tien coc"
                        : "Tien coc: " + muonTraCursor.getDouble(3);

                String phat = muonTraCursor.isNull(4)
                        ? "Khong co xu phat"
                        : "Ly do: " + safeText(muonTraCursor.getString(4))
                        + "\nTien phat: " + muonTraCursor.getDouble(5)
                        + "\nNgay phat: " + safeText(muonTraCursor.getString(6));

                addText("\n--- Chi tiet muon ---\n" + chiTiet + "\n" + tienCoc + "\n" + phat);
            }
        } finally {
            if (muonTraCursor != null) {
                muonTraCursor.close();
            }
        }
    }

    private void loadAdminInfo(String tenDangNhap) {
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT HoTen, VaiTro FROM Admin WHERE TenDangNhap = ?", new String[]{tenDangNhap});
            if (cursor.moveToFirst()) {
                addText("Ten dang nhap: " + tenDangNhap);
                addText("Ho ten: " + safeText(cursor.getString(0)));
                addText("Vai tro: " + safeText(cursor.getString(1)));
            } else {
                addText("Khong tim thay thong tin quan tri.");
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private void addText(String content) {
        TextView tv = new TextView(requireContext());
        tv.setText(content);
        tv.setTextSize(16);
        tv.setPadding(0, 12, 0, 12);
        int btnIndex = layoutThongTin.indexOfChild(btnDangXuat);
        if (btnIndex >= 0) {
            layoutThongTin.addView(tv, btnIndex);
        } else {
            layoutThongTin.addView(tv);
        }
    }

    private void performLogout() {
        SessionManager.clearSession(requireContext());
        SessionManager.syncAuditSession(requireContext(), null);
        Toast.makeText(requireContext(), "Da dang xuat", Toast.LENGTH_SHORT).show();

        getParentFragmentManager().beginTransaction()
                .replace(R.id.nav_host_fragment, new HomeFragment())
                .commit();
    }

    @Override
    public void onDestroyView() {
        SessionManager.unregisterObserver(sessionObserver);
        if (db != null && db.isOpen()) {
            db.close();
        }
        super.onDestroyView();
    }

    private String safeText(String value) {
        return value == null ? "" : value;
    }

    private void clearDynamicInfoViews() {
        for (int i = layoutThongTin.getChildCount() - 1; i >= 0; i--) {
            View child = layoutThongTin.getChildAt(i);
            if (child.getId() != R.id.btnDangXuat) {
                layoutThongTin.removeViewAt(i);
            }
        }
    }
}
