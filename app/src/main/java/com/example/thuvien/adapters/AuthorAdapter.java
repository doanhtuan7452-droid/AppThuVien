package com.example.thuvien.adapters;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.Author;

import java.util.List;

public class AuthorAdapter extends RecyclerView.Adapter<AuthorAdapter.AuthorViewHolder> {

    public interface OnAuthorClickListener {
        void onEdit(Author author);
        void onDelete(Author author);
    }

    private List<Author> authorList;
    private OnAuthorClickListener listener;

    public AuthorAdapter(List<Author> authorList, OnAuthorClickListener listener) {
        this.authorList = authorList;
        this.listener = listener;
    }

    @Override
    public AuthorViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_author, parent, false);
        return new AuthorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AuthorViewHolder holder, int position) {
        Author author = authorList.get(position);
        holder.tvTen.setText(author.getTenTacGia());
        holder.tvMa.setText("Ma: " + author.getMaTacGia());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(author));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(author));
    }

    @Override
    public int getItemCount() {
        return authorList.size();
    }

    static class AuthorViewHolder extends RecyclerView.ViewHolder {
        TextView tvTen, tvMa;
        ImageButton btnEdit, btnDelete;

        public AuthorViewHolder(View itemView) {
            super(itemView);
            tvTen = itemView.findViewById(R.id.tvTenTacGia);
            tvMa = itemView.findViewById(R.id.tvMaTacGia);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}