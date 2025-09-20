package com.example.thuvien;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.AuthorAdapter;
import com.example.thuvien.MyQueryDB;
import com.example.thuvien.Author;

import java.util.*;

public class ManageAuthorActivity extends AppCompatActivity {

    EditText edtMa, edtTen, edtQuocTich, edtNgaySinh;
    Button btnLuu;
    RecyclerView recyclerView;
    AuthorAdapter adapter;
    List<Author> authors;
    MyQueryDB db;
    Author authorDangSua = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_author);

        edtMa = findViewById(R.id.edtMaTacGia);
        edtTen = findViewById(R.id.edtTenTacGia);
        edtQuocTich = findViewById(R.id.edtQuocTich);
        edtNgaySinh = findViewById(R.id.edtNgaySinh);
        btnLuu = findViewById(R.id.btnLuuTacGia);
        recyclerView = findViewById(R.id.recyclerTacGia);

        db = new MyQueryDB(this);
        authors = db.getAllAuthors();

        adapter = new AuthorAdapter(authors, new AuthorAdapter.OnAuthorClickListener() {
            @Override
            public void onEdit(Author author) {
                authorDangSua = author;
                edtMa.setText(author.getMaTacGia());
                edtMa.setEnabled(false);
                edtTen.setText(author.getTenTacGia());
                edtQuocTich.setText(author.getQuocTich());
                edtNgaySinh.setText(author.getNgaySinh());
            }

            @Override
            public void onDelete(Author author) {
                db.deleteAuthor(author.getMaTacGia());
                authors.clear();
                authors.addAll(db.getAllAuthors());
                adapter.notifyDataSetChanged();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnLuu.setOnClickListener(v -> {
            String ma = edtMa.getText().toString().trim();
            String ten = edtTen.getText().toString().trim();
            String qt = edtQuocTich.getText().toString().trim();
            String ns = edtNgaySinh.getText().toString().trim();

            if (ma.isEmpty() || ten.isEmpty()) {
                Toast.makeText(this, "Hãy nhập đầy đủ tên và mã", Toast.LENGTH_SHORT).show();
                return;
            }

            Author a = new Author(ma, ten, qt, ns);
            if (authorDangSua == null) {
                db.addAuthor(a);
            } else {
                db.updateAuthor(a);
                edtMa.setEnabled(true);
                authorDangSua = null;
            }

            edtMa.setText("");
            edtTen.setText("");
            edtQuocTich.setText("");
            edtNgaySinh.setText("");

            authors.clear();
            authors.addAll(db.getAllAuthors());
            adapter.notifyDataSetChanged();
        });
    }
}