package com.example.thuvien.activities;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.BaoTapChiAdapter;
import com.example.thuvien.R;
import com.example.thuvien.models.BaoTapChi;

import java.util.ArrayList;
import java.util.List;

public class BaoTapChiActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private List<BaoTapChi> danhSachBao;
    private BaoTapChiAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bao_tap_chi);

        recyclerView = findViewById(R.id.recyclerBaoTapChi);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Bao - Tap chi");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        danhSachBao = layDuLieuBao();
        adapter = new BaoTapChiAdapter(danhSachBao);
        recyclerView.setAdapter(adapter);
    }

    private List<BaoTapChi> layDuLieuBao() {
        List<BaoTapChi> list = new ArrayList<>();
        list.add(new BaoTapChi("Nghien cuu Dong Bac A", "7(209)/2018", "27/07/2018"));
        list.add(new BaoTapChi("Kinh te va Du bao", "8(23)/2018", "28/08/2018"));
        return list;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
