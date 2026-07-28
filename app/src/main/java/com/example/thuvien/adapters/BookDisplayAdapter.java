package com.example.thuvien.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.BookDisplay;

import java.util.ArrayList;
import java.util.List;

public class BookDisplayAdapter extends RecyclerView.Adapter<BookDisplayAdapter.ViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(BookDisplay book);
    }

    private List<BookDisplay> books;
    private final OnBookClickListener listener;

    public BookDisplayAdapter(List<BookDisplay> books, OnBookClickListener listener) {
        this.books = books == null ? new ArrayList<>() : books;
        this.listener = listener;
    }

    public void updateList(List<BookDisplay> newList) {
        this.books = newList == null ? new ArrayList<>() : newList;
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book_display, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int pos) {
        BookDisplay b = books.get(pos);
        holder.tvTen.setText("Ma sach: " + safeText(b.getMaSach()));
        holder.tvTua.setText("Tua: " + safeText(b.getTuaSach()));
        holder.tvTacGia.setText("Tac gia: " + safeText(b.getTacGia()));
        int resID = holder.itemView.getContext().getResources()
                .getIdentifier(b.getHinhAnh(), "drawable", holder.itemView.getContext().getPackageName());
        holder.img.setImageResource(resID > 0 ? resID : R.drawable.ic_book_placeholder);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onBookClick(b);
            }
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvTen;
        TextView tvTua;
        TextView tvTacGia;

        public ViewHolder(View v) {
            super(v);
            img = v.findViewById(R.id.imgBook);
            tvTen = v.findViewById(R.id.tvTenSach);
            tvTua = v.findViewById(R.id.tvTuaSach);
            tvTacGia = v.findViewById(R.id.tvTacGia);
        }
    }

    private String safeText(String value) {
        return value == null ? "" : value;
    }
}
