package com.example.thuvien;

import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;
import java.util.ArrayList;
import java.util.List;

public class DanhSachSachFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText edtSearch;
    private BookDisplayAdapter adapter;
    private List<BookDisplay> allBooks;
    private MyQueryDB db;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_danhsachsach, container, false);

        recyclerView = view.findViewById(R.id.recyclerBookList);
        edtSearch = view.findViewById(R.id.edtSearchBook);
        db = new MyQueryDB(requireContext());

        allBooks = db.getAllBookDisplays();
        adapter = new BookDisplayAdapter(allBooks, book -> {
            Intent i = new Intent(requireContext(), BookDetailActivity.class);
            i.putExtra("MaSach", book.getMaSach());
            startActivity(i);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        // Lọc khi người dùng nhập
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterBooks(s.toString());
            }

            @Override public void afterTextChanged(Editable s) { }
        });

        return view;
    }

    private void filterBooks(String query) {
        List<BookDisplay> filtered = new ArrayList<>();
        for (BookDisplay b : allBooks) {
            if (b.getMaSach().toLowerCase().contains(query.toLowerCase()) ||
                    b.getTacGia().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(b);
            }
        }
        adapter.updateList(filtered);  // phương thức cần có trong adapter
    }
}

