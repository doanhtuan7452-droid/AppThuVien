package com.example.thuvien.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;

import com.example.thuvien.services.AdminActionProxy;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.activities.ActivityLogActivity;
import com.example.thuvien.activities.AdminActivity;
import com.example.thuvien.activities.BaoTapChiActivity;
import com.example.thuvien.activities.BookListActivity;
import com.example.thuvien.activities.CardActivity;
import com.example.thuvien.activities.MuonTraActivity;
import com.example.thuvien.activities.XuPhatActivity;
import com.example.thuvien.session.SessionUser;

public class ChucNangFragment extends Fragment {

    public ChucNangFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_chucnang, container, false);
        SessionUser sessionUser = SessionManager.getCurrentUser(requireContext());

        LinearLayout layoutTimSach = view.findViewById(R.id.layoutTimSach);
        LinearLayout layoutBaoTapChi = view.findViewById(R.id.layoutBaoTapChi);
        LinearLayout layoutLog = view.findViewById(R.id.layoutLog);
        LinearLayout layoutQLSach = view.findViewById(R.id.layoutQLSach);
        LinearLayout layoutTheThuVien = view.findViewById(R.id.layoutTheThuVien);
        LinearLayout layoutQLAdmin = view.findViewById(R.id.layoutQLAdmin);
        LinearLayout layoutQLMuonTra = view.findViewById(R.id.layoutQLMuonTra);
        LinearLayout layoutQLXuPhat = view.findViewById(R.id.layoutQLXuPhat);

        if (sessionUser.isAdmin()) {
            layoutTimSach.setVisibility(View.VISIBLE);
            layoutBaoTapChi.setVisibility(View.VISIBLE);
            layoutLog.setVisibility(View.VISIBLE);
            layoutQLSach.setVisibility(View.VISIBLE);
            layoutTheThuVien.setVisibility(View.VISIBLE);
            layoutQLAdmin.setVisibility(View.VISIBLE);
            layoutQLMuonTra.setVisibility(View.VISIBLE);
            layoutQLXuPhat.setVisibility(View.VISIBLE);
        } else {
            // Guest/student can only browse public features.
            layoutTimSach.setVisibility(View.VISIBLE);
            layoutBaoTapChi.setVisibility(View.VISIBLE);
            layoutLog.setVisibility(View.GONE);
            layoutQLSach.setVisibility(View.GONE);
            layoutTheThuVien.setVisibility(View.GONE);
            layoutQLAdmin.setVisibility(View.GONE);
            layoutQLMuonTra.setVisibility(View.GONE);
            layoutQLXuPhat.setVisibility(View.GONE);
        }

        AdminActionProxy adminActionProxy = new AdminActionProxy(this);

        layoutTimSach.setOnClickListener(v -> getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.nav_host_fragment, new DanhSachSachFragment())
                .addToBackStack(null)
                .commit());

        layoutBaoTapChi.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), BaoTapChiActivity.class)));

        layoutLog.setOnClickListener(v -> adminActionProxy.launch(ActivityLogActivity.class));
        layoutQLSach.setOnClickListener(v -> adminActionProxy.launch(BookListActivity.class));
        layoutTheThuVien.setOnClickListener(v -> adminActionProxy.launch(CardActivity.class));
        layoutQLAdmin.setOnClickListener(v -> adminActionProxy.launch(AdminActivity.class));
        layoutQLMuonTra.setOnClickListener(v -> adminActionProxy.launch(MuonTraActivity.class));
        layoutQLXuPhat.setOnClickListener(v -> adminActionProxy.launch(XuPhatActivity.class));

        return view;
    }
}
