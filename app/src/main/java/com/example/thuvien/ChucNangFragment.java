package com.example.thuvien;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;

public class ChucNangFragment extends Fragment {

    public ChucNangFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_chucnang, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE);
        String role = prefs.getString("role", "guest");

        LinearLayout layoutTimSach = view.findViewById(R.id.layoutTimSach);
        LinearLayout layoutBaoTapChi = view.findViewById(R.id.layoutBaoTapChi);
        LinearLayout layoutLog = view.findViewById(R.id.layoutLog);
        LinearLayout layoutQLSach = view.findViewById(R.id.layoutQLSach);
        LinearLayout layoutTheThuVien = view.findViewById(R.id.layoutTheThuVien);
        LinearLayout layoutQLAdmin = view.findViewById(R.id.layoutQLAdmin);
        LinearLayout layoutQLMuonTra = view.findViewById(R.id.layoutQLMuonTra);
        LinearLayout layoutQLXuPhat = view.findViewById(R.id.layoutQLXuPhat);

        // Hiển thị tùy theo vai trò
        if ("admin".equals(role)) {
            layoutTimSach.setVisibility(View.VISIBLE);
            layoutBaoTapChi.setVisibility(View.VISIBLE);
            layoutLog.setVisibility(View.VISIBLE);
            layoutQLSach.setVisibility(View.VISIBLE);
            layoutTheThuVien.setVisibility(View.VISIBLE);
            layoutQLAdmin.setVisibility(View.VISIBLE);
            layoutQLMuonTra.setVisibility(View.VISIBLE);
            layoutQLXuPhat.setVisibility(View.VISIBLE);
        } else if ("student".equals(role)) {
            layoutTimSach.setVisibility(View.VISIBLE);
            layoutBaoTapChi.setVisibility(View.VISIBLE);
            layoutLog.setVisibility(View.GONE);
            layoutQLSach.setVisibility(View.GONE);
            layoutTheThuVien.setVisibility(View.GONE);
            layoutQLAdmin.setVisibility(View.GONE);
            layoutQLMuonTra.setVisibility(View.GONE);
            layoutQLXuPhat.setVisibility(View.GONE);
        } else {
            layoutTimSach.setVisibility(View.VISIBLE);
            layoutBaoTapChi.setVisibility(View.VISIBLE);
            layoutLog.setVisibility(View.GONE);
            layoutQLSach.setVisibility(View.GONE);
            layoutTheThuVien.setVisibility(View.GONE);
            layoutQLAdmin.setVisibility(View.GONE);
            layoutQLMuonTra.setVisibility(View.GONE);
            layoutQLXuPhat.setVisibility(View.GONE);
        }

        // Ô "Tìm sách" -> mở DanhSachSachFragment

        layoutTimSach.setOnClickListener(v -> {
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.nav_host_fragment, new DanhSachSachFragment())
                    .addToBackStack(null)
                    .commit();
        });

        // Ô "Báo - Tạp chí"

        layoutBaoTapChi.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), BaoTapChiActivity.class);
            startActivity(intent);
        });

        // Ô "Log"

        layoutLog.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), ActivityLogActivity.class);
            startActivity(intent);
        });

        //Ô "Quản lý sách"

        layoutQLSach.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), BookListActivity.class);
            startActivity(intent);
        });

        //Ô "Quản lý Thẻ Thư Viện"

        layoutTheThuVien.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), CardActivity.class);
            startActivity(intent);
        });

        //Ô "Quản lý Admin"

        layoutQLAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), AdminActivity.class);
            startActivity(intent);
        });

        //Ô "Quản lý Mượn trả"

        layoutQLMuonTra.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), MuonTraActivity.class);
            startActivity(intent);
        });

        //Ô "Quản lý Xử phạt"

        layoutQLXuPhat.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), XuPhatActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
