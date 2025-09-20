package com.example.thuvien;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BaoTapChiActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    List<BaoTapChi> danhSachBao;
    BaoTapChiAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bao_tap_chi);

        recyclerView = findViewById(R.id.recyclerBaoTapChi);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        // Thiết lập Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Tác giả");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // hiển thị nút back
        danhSachBao = layDuLieuBao();
        adapter = new BaoTapChiAdapter(danhSachBao);
        recyclerView.setAdapter(adapter);
    }

    private List<BaoTapChi> layDuLieuBao() {
        List<BaoTapChi> list = new ArrayList<>();
        list.add(new BaoTapChi("Nghiên cứu Đông Bắc Á", "7(209)/2018", "27/07/2038"));
        list.add(new BaoTapChi("Kinh tế và Dự báo", "8(23)/2018", "28/08/2038"));
        // Thêm các mục khác
        return list;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Quay về màn hình trước
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
