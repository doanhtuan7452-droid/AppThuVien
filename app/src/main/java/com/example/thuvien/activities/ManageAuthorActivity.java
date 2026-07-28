package com.example.thuvien.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.AuthorAdapter;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.Author;

import java.util.ArrayList;
import java.util.List;

public class ManageAuthorActivity extends AppCompatActivity {

    private EditText edtMa;
    private EditText edtTen;
    private EditText edtQuocTich;
    private EditText edtNgaySinh;
    private Button btnLuu;
    private RecyclerView recyclerView;
    private AuthorAdapter adapter;
    private final List<Author> authors = new ArrayList<>();
    private LibraryServiceFacade libraryFacade;
    private Author authorDangSua = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_manage_author);

        edtMa = findViewById(R.id.edtMaTacGia);
        edtTen = findViewById(R.id.edtTenTacGia);
        edtQuocTich = findViewById(R.id.edtQuocTich);
        edtNgaySinh = findViewById(R.id.edtNgaySinh);
        btnLuu = findViewById(R.id.btnLuuTacGia);
        recyclerView = findViewById(R.id.recyclerTacGia);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        authors.addAll(libraryFacade.getAllAuthors());

        adapter = new AuthorAdapter(authors, new AuthorAdapter.OnAuthorClickListener() {
            @Override
            public void onEdit(Author author) {
                authorDangSua = author;
                edtMa.setText(author.getMaTacGia());
                edtMa.setEnabled(false);
                edtTen.setText(author.getTenTacGia());
                edtQuocTich.setText(author.getQuocTich());
                edtNgaySinh.setText(author.getNgaySinh());
                btnLuu.setText("Cap nhat");
            }

            @Override
            public void onDelete(Author author) {
                boolean deleted = libraryFacade.deleteAuthor(author.getMaTacGia());
                if (!deleted) {
                    Toast.makeText(ManageAuthorActivity.this,
                            "Khong the xoa tac gia dang duoc lien ket",
                            Toast.LENGTH_LONG).show();
                    return;
                }
                Toast.makeText(ManageAuthorActivity.this, "Da xoa tac gia", Toast.LENGTH_SHORT).show();
                reloadData();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnLuu.setOnClickListener(v -> saveAuthor());
    }

    private void saveAuthor() {
        String ma = edtMa.getText().toString().trim();
        String ten = edtTen.getText().toString().trim();
        String qt = edtQuocTich.getText().toString().trim();
        String ns = edtNgaySinh.getText().toString().trim();

        if (ma.isEmpty() || ten.isEmpty()) {
            Toast.makeText(this, "Hay nhap day du ma va ten tac gia", Toast.LENGTH_SHORT).show();
            return;
        }

        Author a = new Author(ma, ten, qt, ns);
        boolean success;
        if (authorDangSua == null) {
            success = libraryFacade.addAuthor(a);
        } else {
            success = libraryFacade.updateAuthor(a);
        }

        if (!success) {
            Toast.makeText(this, "Luu tac gia that bai. Kiem tra ma tac gia trung lap", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "Da luu tac gia", Toast.LENGTH_SHORT).show();
        resetForm();
        reloadData();
    }

    private void reloadData() {
        authors.clear();
        authors.addAll(libraryFacade.getAllAuthors());
        adapter.notifyDataSetChanged();
    }

    private void resetForm() {
        authorDangSua = null;
        edtMa.setEnabled(true);
        edtMa.setText("");
        edtTen.setText("");
        edtQuocTich.setText("");
        edtNgaySinh.setText("");
        btnLuu.setText("Luu");
    }
}
