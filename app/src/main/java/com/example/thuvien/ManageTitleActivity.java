package com.example.thuvien;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.example.thuvien.R;
import com.example.thuvien.MyQueryDB;
import com.example.thuvien.Title;
import com.example.thuvien.TitleAdapter;

import java.util.*;

public class ManageTitleActivity extends AppCompatActivity {

    EditText edtMa, edtTieuDe, edtNXB, edtNam, edtMoTa, edtNgonNgu, edtTrang, edtHinh;
    Button btnLuu;
    RecyclerView recycler;
    List<Title> titles;
    TitleAdapter adapter;
    MyQueryDB db;
    Title suaTua = null;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_manage_title);

        edtMa = findViewById(R.id.edtMaTua);
        edtTieuDe = findViewById(R.id.edtTieuDe);
        edtNXB = findViewById(R.id.edtNXB);
        edtNam = findViewById(R.id.edtNamXB);
        edtMoTa = findViewById(R.id.edtMoTa);
        edtNgonNgu = findViewById(R.id.edtNgonNgu);
        edtTrang = findViewById(R.id.edtSoTrang);
        edtHinh = findViewById(R.id.edtHinhAnh);
        btnLuu = findViewById(R.id.btnLuuTua);
        recycler = findViewById(R.id.recyclerTua);

        db = new MyQueryDB(this);
        titles = db.getAllTitles();

        adapter = new TitleAdapter(titles, new TitleAdapter.OnTitleClickListener() {
            @Override
            public void onEdit(Title t) {
                suaTua = t;
                edtMa.setText(t.getMaTua());
                edtMa.setEnabled(false);
                edtTieuDe.setText(t.getTieuDe());
                edtNXB.setText(t.getNhaXuatBan());
                edtNam.setText(String.valueOf(t.getNamXuatBan()));
                edtMoTa.setText(t.getMoTa());
                edtNgonNgu.setText(t.getNgonNgu());
                edtTrang.setText(String.valueOf(t.getSoTrang()));
                edtHinh.setText(t.getHinhAnh());
            }

            @Override
            public void onDelete(Title t) {
                db.deleteTitle(t.getMaTua());
                titles.clear();
                titles.addAll(db.getAllTitles());
                adapter.notifyDataSetChanged();
            }
        });

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        btnLuu.setOnClickListener(v -> {
            String ma = edtMa.getText().toString().trim();
            String tieuDe = edtTieuDe.getText().toString().trim();
            String nxb = edtNXB.getText().toString().trim();
            int nam = Integer.parseInt(edtNam.getText().toString().trim());
            String moTa = edtMoTa.getText().toString().trim();
            String ngonNgu = edtNgonNgu.getText().toString().trim();
            int trang = Integer.parseInt(edtTrang.getText().toString().trim());
            String hinh = edtHinh.getText().toString().trim();

            Title t = new Title(ma, tieuDe, nxb, nam, moTa, ngonNgu, trang, hinh);

            if (suaTua == null) db.addTitle(t);
            else {
                db.updateTitle(t);
                edtMa.setEnabled(true);
                suaTua = null;
            }

            edtMa.setText("");
            edtTieuDe.setText("");
            edtNXB.setText("");
            edtNam.setText("");
            edtMoTa.setText("");
            edtNgonNgu.setText("");
            edtTrang.setText("");
            edtHinh.setText("");

            titles.clear();
            titles.addAll(db.getAllTitles());
            adapter.notifyDataSetChanged();
        });
    }
}