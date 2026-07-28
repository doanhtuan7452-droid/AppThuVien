package com.example.thuvien.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.BookDisplayAdapter;
import com.example.thuvien.services.ManageBook;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.session.SessionManager;
import com.example.thuvien.models.BookDisplay;

import java.util.ArrayList;
import java.util.List;

public class BookListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private LibraryServiceFacade libraryFacade;
    private final List<BookDisplay> books = new ArrayList<>();
    private BookDisplayAdapter adapter;
    private Button btnToManageBooks;
    private Button btnToManageTitles;
    private Button btnToManageAuthors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!SessionManager.requireAdmin(this)) {
            return;
        }
        setContentView(R.layout.activity_book_list);

        libraryFacade = LibraryServiceFacade.createDefault(this);
        recyclerView = findViewById(R.id.recyclerBookList);
        btnToManageBooks = findViewById(R.id.btnToManageBooks);
        btnToManageTitles = findViewById(R.id.btnToManageTitles);
        btnToManageAuthors = findViewById(R.id.btnToManageAuthors);

        books.addAll(libraryFacade.getAllBookDisplays());
        adapter = new BookDisplayAdapter(books, book -> {
            Intent i = new Intent(BookListActivity.this, BookDetailActivity.class);
            i.putExtra("MaSach", book.getMaSach());
            startActivity(i);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnToManageBooks.setOnClickListener(v ->
                startActivity(new Intent(BookListActivity.this, ManageBook.class)));
        btnToManageTitles.setOnClickListener(v ->
                startActivity(new Intent(BookListActivity.this, ManageTitleActivity.class)));
        btnToManageAuthors.setOnClickListener(v ->
                startActivity(new Intent(BookListActivity.this, ManageAuthorActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (libraryFacade == null || adapter == null) {
            return;
        }
        books.clear();
        books.addAll(libraryFacade.getAllBookDisplays());
        adapter.notifyDataSetChanged();
    }
}
