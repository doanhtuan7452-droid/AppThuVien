package com.example.thuvien;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import com.example.thuvien.R;
import com.example.thuvien.BookDisplay;
import java.util.ArrayList;
import java.util.List;

public class BookDisplayAdapter extends RecyclerView.Adapter<BookDisplayAdapter.ViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(BookDisplay book);
    }

    private List<BookDisplay> books;
    private OnBookClickListener listener;
    public void updateList(List<BookDisplay> newList) {
        this.books = newList;
        notifyDataSetChanged();
    }

    public BookDisplayAdapter(List<BookDisplay> books, OnBookClickListener listener) {
        this.books = books;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book_display, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int pos) {
        BookDisplay b = books.get(pos);
        holder.tvTen.setText("Mã sách: " + b.getMaSach());
        holder.tvTua.setText("Tựa: " + b.getTuaSach());
        holder.tvTacGia.setText("Tác giả: " + b.getTacGia());
        int resID = holder.itemView.getContext().getResources()
                .getIdentifier(b.getHinhAnh(), "drawable", holder.itemView.getContext().getPackageName());
        holder.img.setImageResource(resID > 0 ? resID : R.drawable.ic_launcher_background);

        holder.itemView.setOnClickListener(v -> listener.onBookClick(b));
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvTen, tvTua, tvTacGia;

        public ViewHolder(View v) {
            super(v);
            img = v.findViewById(R.id.imgBook);
            tvTen = v.findViewById(R.id.tvTenSach);
            tvTua = v.findViewById(R.id.tvTuaSach);
            tvTacGia = v.findViewById(R.id.tvTacGia);
        }
    }
}
