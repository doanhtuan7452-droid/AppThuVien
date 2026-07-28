package com.example.thuvien.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.BookAdapter;
import com.example.thuvien.session.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.Book;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ManageBook extends AppCompatActivity {

    private RecyclerView recyclerView;
    private LibraryServiceFacade libraryFacade;
    private BookAdapter adapter;
    private final List<Book> books = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_manage_book);

        recyclerView = findViewById(R.id.recyclerViewBooks);
        FloatingActionButton btnAddBook = findViewById(R.id.btnAddBook);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        books.addAll(libraryFacade.getAllBooks());

        adapter = new BookAdapter(this, books, new BookAdapter.OnBookClickListener() {
            @Override
            public void onEdit(Book book) {
                Intent intent = new Intent(ManageBook.this, AddEditBookActivity.class);
                intent.putExtra("book", book.copy());
                startActivity(intent);
            }

            @Override
            public void onDelete(Book book) {
                new AlertDialog.Builder(ManageBook.this)
                        .setTitle("Danh dau sach mat")
                        .setMessage("Ban co chac chan muon danh dau sach nay la mat?")
                        .setPositiveButton("Dong y", (dialog, which) -> {
                            boolean updated = libraryFacade.markBookAsLost(book.getMaSach());
                            if (updated) {
                                Toast.makeText(ManageBook.this, "Da cap nhat trang thai sach", Toast.LENGTH_SHORT).show();
                                reloadData();
                            } else {
                                Toast.makeText(ManageBook.this, "Cap nhat that bai", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Huy", null)
                        .show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAddBook.setOnClickListener(view -> {
            Intent intent = new Intent(ManageBook.this, AddEditBookActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        reloadData();
    }

    private void reloadData() {
        books.clear();
        books.addAll(libraryFacade.getAllBooks());
        adapter.notifyDataSetChanged();
    }
}
