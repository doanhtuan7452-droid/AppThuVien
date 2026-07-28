package com.example.thuvien.adapters;

import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.Title;

import java.util.List;

public class TitleAdapter extends RecyclerView.Adapter<TitleAdapter.TitleViewHolder> {

    public interface OnTitleClickListener {
        void onEdit(Title title);
        void onDelete(Title title);
    }

    private List<Title> titleList;
    private OnTitleClickListener listener;

    public TitleAdapter(List<Title> titleList, OnTitleClickListener listener) {
        this.titleList = titleList;
        this.listener = listener;
    }

    @Override
    public TitleViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_title, parent, false);
        return new TitleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TitleViewHolder holder, int position) {
        Title t = titleList.get(position);
        holder.tvTieuDe.setText(t.getTieuDe());
        holder.tvMaTua.setText("Ma: " + t.getMaTua());
        holder.tvNXB.setText("NXB: " + t.getNhaXuatBan());
        holder.tvNam.setText("Nam: " + t.getNamXuatBan());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(t));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(t));
    }

    @Override
    public int getItemCount() {
        return titleList.size();
    }

    static class TitleViewHolder extends RecyclerView.ViewHolder {
        TextView tvTieuDe, tvMaTua, tvNXB, tvNam;
        ImageButton btnEdit, btnDelete;

        public TitleViewHolder(View itemView) {
            super(itemView);
            tvTieuDe = itemView.findViewById(R.id.tvTieuDe);
            tvMaTua = itemView.findViewById(R.id.tvMaTua);
            tvNXB = itemView.findViewById(R.id.tvNXB);
            tvNam = itemView.findViewById(R.id.tvNamXuatBan);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}