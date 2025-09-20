package com.example.thuvien;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.example.thuvien.R;
import com.example.thuvien.BookAdapter;
import com.example.thuvien.MyQueryDB;
import com.example.thuvien.Book;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ManageBook extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MyQueryDB db;
    private BookAdapter adapter;
    private List<Book> books;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_book);

        recyclerView = findViewById(R.id.recyclerViewBooks);
        FloatingActionButton btnAddBook = findViewById(R.id.btnAddBook);

        db = new MyQueryDB(this);
        books = db.getAllBooks();

        adapter = new BookAdapter(this, books, new BookAdapter.OnBookClickListener() {
            @Override
            public void onEdit(Book book) {
                Intent intent = new Intent(ManageBook.this, AddEditBookActivity.class);
                intent.putExtra("book", book);
                startActivity(intent);
            }

            @Override
            public void onDelete(Book book) {
                db.markBookAsLost(book.getMaSach());
                recreate();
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
        books.clear();
        books.addAll(db.getAllBooks());
        adapter.notifyDataSetChanged();
    }
}
