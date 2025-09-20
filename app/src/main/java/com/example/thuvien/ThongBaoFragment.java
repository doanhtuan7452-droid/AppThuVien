package com.example.thuvien;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ThongBaoFragment extends Fragment {

    private RecyclerView recyclerView;
    private ThongBaoAdapter adapter;
    private List<ThongBao> thongBaoList;

    private static final int REQUEST_THEM_THONG_BAO = 100;
    private static final int REQUEST_CHI_TIET = 200;

    public ThongBaoFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_thongbao, container, false);

        recyclerView = view.findViewById(R.id.recyclerThongBao);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        thongBaoList = new ArrayList<>();
        thongBaoList.add(new ThongBao("Bảo trì hệ thống", "Thư viện sẽ bảo trì vào ngày 10/07", "09/07/2025"));
        // Có thể thêm nhiều mẫu khác tại đây

//Kho sách được bổ sung
//Đã nhập về 200 đầu sách mới từ nhiều tác giả nổi tiếng trên toàn thế giới!

        adapter = new ThongBaoAdapter(thongBaoList);
        recyclerView.setAdapter(adapter);

        // Bắt sự kiện nút thêm thông báo
        ImageView btnThem = view.findViewById(R.id.btnThemThongBao);
        btnThem.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), DangThongBaoActivity.class);
            startActivityForResult(intent, REQUEST_THEM_THONG_BAO);
        });

        return view;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_THEM_THONG_BAO && resultCode == Activity.RESULT_OK && data != null) {
            String tieuDe = data.getStringExtra("tieude");
            String noiDung = data.getStringExtra("noidung");
            String ngay = data.getStringExtra("ngay");

            ThongBao moi = new ThongBao(tieuDe, noiDung, ngay);
            thongBaoList.add(0, moi); // thêm đầu danh sách
            adapter.notifyItemInserted(0);
            recyclerView.scrollToPosition(0); // cuộn về đầu
        }
        if (requestCode == REQUEST_CHI_TIET && resultCode == Activity.RESULT_OK && data != null) {
            if (data.getBooleanExtra("delete", false)) {
                String tieude = data.getStringExtra("tieude");
                for (int i = 0; i < thongBaoList.size(); i++) {
                    if (thongBaoList.get(i).getTieuDe().equals(tieude)) {
                        thongBaoList.remove(i);
                        adapter.notifyItemRemoved(i);
                        break;
                    }
                }
            }
        }
    }
}
