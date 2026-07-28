package com.example.thuvien.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.adapters.BookDisplayAdapter;
import com.example.thuvien.strategies.ContainsBookSearchStrategy;
import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.R;
import com.example.thuvien.activities.BookDetailActivity;
import com.example.thuvien.strategies.BookSearchStrategy;
import com.example.thuvien.models.BookDisplay;

import java.util.ArrayList;
import java.util.List;

public class DanhSachSachFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText edtSearch;
    private BookDisplayAdapter adapter;
    private List<BookDisplay> allBooks = new ArrayList<>();
    private LibraryServiceFacade libraryFacade;
    private BookSearchStrategy bookSearchStrategy;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_danhsachsach, container, false);

        recyclerView = view.findViewById(R.id.recyclerBookList);
        edtSearch = view.findViewById(R.id.edtSearchBook);

        libraryFacade = LibraryServiceFacade.createDefault(requireContext());
        bookSearchStrategy = new ContainsBookSearchStrategy();

        allBooks = libraryFacade.getAllBookDisplays();
        adapter = new BookDisplayAdapter(new ArrayList<>(allBooks), book -> {
            Intent i = new Intent(requireContext(), BookDetailActivity.class);
            i.putExtra("MaSach", book.getMaSach());
            startActivity(i);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterBooks(s == null ? "" : s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        allBooks = libraryFacade.getAllBookDisplays();
        filterBooks(edtSearch == null ? "" : edtSearch.getText().toString());
    }

    private void filterBooks(String query) {
        List<BookDisplay> filtered = bookSearchStrategy.filter(allBooks, query);
        adapter.updateList(filtered);
    }
}
