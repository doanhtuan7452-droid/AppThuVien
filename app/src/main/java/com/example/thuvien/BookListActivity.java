package com.example.thuvien;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.example.thuvien.R;
import com.example.thuvien.BookDisplayAdapter;
import com.example.thuvien.MyQueryDB;
import com.example.thuvien.BookDisplay;

import java.util.List;

public class BookListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    MyQueryDB db;
    List<BookDisplay> books;
    Button btnToManageBooks, btnToManageTitles, btnToManageAuthors;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_list);

        db = new MyQueryDB(this);
        recyclerView = findViewById(R.id.recyclerBookList);
        btnToManageBooks = findViewById(R.id.btnToManageBooks);
        btnToManageTitles = findViewById(R.id.btnToManageTitles);
        btnToManageAuthors = findViewById(R.id.btnToManageAuthors);

        // Load danh sách sách
        books = db.getAllBookDisplays();
        BookDisplayAdapter adapter = new BookDisplayAdapter(books, book -> {
            Intent i = new Intent(BookListActivity.this, BookDetailActivity.class);
            i.putExtra("MaSach", book.getMaSach());
            startActivity(i);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Sự kiện điều hướng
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
        books.clear();
        books.addAll(db.getAllBookDisplays());
        recyclerView.getAdapter().notifyDataSetChanged();
    }
}
