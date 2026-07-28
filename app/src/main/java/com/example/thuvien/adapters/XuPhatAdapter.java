package com.example.thuvien.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.XuPhat;

import java.util.List;

public class XuPhatAdapter extends RecyclerView.Adapter<XuPhatAdapter.ViewHolder> {

    private final List<XuPhat> list;
    private final Context context;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(XuPhat xuPhat);
    }

    public XuPhatAdapter(Context context, List<XuPhat> list, OnItemClickListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMaPhat, tvLyDo, tvSoTien, tvNgay;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMaPhat = itemView.findViewById(R.id.tvMaPhat);
            tvLyDo = itemView.findViewById(R.id.tvLyDo);
            tvSoTien = itemView.findViewById(R.id.tvSoTienPhat);
            tvNgay = itemView.findViewById(R.id.tvNgayPhat);
        }

        public void bind(final XuPhat xuPhat, final OnItemClickListener listener) {
            tvMaPhat.setText("Ma phat: " + xuPhat.getMaPhat());
            tvLyDo.setText("Ly do: " + xuPhat.getLyDo());
            tvSoTien.setText("Tien: " + xuPhat.getSoTienPhat() + "VND");
            tvNgay.setText("Ngay: " + xuPhat.getNgayPhat());

            itemView.setOnClickListener(v -> listener.onItemClick(xuPhat));
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_xu_phat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(list.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
