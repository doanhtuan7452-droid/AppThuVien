package com.example.thuvien.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.adapters.ThongBaoAdapter;
import com.example.thuvien.activities.DangThongBaoActivity;
import com.example.thuvien.activities.ThongBaoChiTietActivity;
import com.example.thuvien.models.ThongBao;

import java.util.ArrayList;
import java.util.List;

public class ThongBaoFragment extends Fragment {

    private RecyclerView recyclerView;
    private ThongBaoAdapter adapter;
    private final List<ThongBao> thongBaoList = new ArrayList<>();
    private ActivityResultLauncher<Intent> addThongBaoLauncher;
    private ActivityResultLauncher<Intent> thongBaoDetailLauncher;

    public ThongBaoFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        addThongBaoLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null) {
                        return;
                    }
                    Intent data = result.getData();
                    String tieuDe = data.getStringExtra("tieude");
                    String noiDung = data.getStringExtra("noidung");
                    String ngay = data.getStringExtra("ngay");

                    if (isBlank(tieuDe) || isBlank(noiDung) || isBlank(ngay)) {
                        return;
                    }

                    ThongBao moi = new ThongBao(tieuDe.trim(), noiDung.trim(), ngay.trim());
                    thongBaoList.add(0, moi);
                    adapter.notifyItemInserted(0);
                    recyclerView.scrollToPosition(0);
                });

        thongBaoDetailLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null) {
                        return;
                    }

                    Intent data = result.getData();
                    if (!data.getBooleanExtra("delete", false)) {
                        return;
                    }

                    String deletedId = data.getStringExtra("id");
                    if (isBlank(deletedId)) {
                        return;
                    }

                    for (int i = 0; i < thongBaoList.size(); i++) {
                        if (deletedId.equals(thongBaoList.get(i).getId())) {
                            thongBaoList.remove(i);
                            adapter.notifyItemRemoved(i);
                            break;
                        }
                    }
                });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_thongbao, container, false);

        recyclerView = view.findViewById(R.id.recyclerThongBao);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        if (thongBaoList.isEmpty()) {
            thongBaoList.add(new ThongBao(
                    "Bao tri he thong",
                    "Thu vien se bao tri vao ngay 10/07/2025",
                    "09/07/2025"
            ));
        }

        adapter = new ThongBaoAdapter(thongBaoList, this::openThongBaoDetail);
        recyclerView.setAdapter(adapter);

        ImageView btnThem = view.findViewById(R.id.btnThemThongBao);
        boolean isAdmin = SessionManager.isAdmin(requireContext());
        btnThem.setVisibility(isAdmin ? View.VISIBLE : View.GONE);
        btnThem.setOnClickListener(v -> {
            if (!SessionManager.isAdmin(requireContext())) {
                Toast.makeText(requireContext(), "Ban khong co quyen dang thong bao", Toast.LENGTH_SHORT).show();
                return;
            }
            addThongBaoLauncher.launch(new Intent(getContext(), DangThongBaoActivity.class));
        });

        return view;
    }

    private void openThongBaoDetail(ThongBao thongBao) {
        Intent intent = new Intent(requireContext(), ThongBaoChiTietActivity.class);
        intent.putExtra("id", thongBao.getId());
        intent.putExtra("tieude", thongBao.getTieuDe());
        intent.putExtra("noidung", thongBao.getNoiDung());
        intent.putExtra("ngay", thongBao.getNgay());
        intent.putExtra("can_delete", SessionManager.isAdmin(requireContext()));
        thongBaoDetailLauncher.launch(intent);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
