package com.example.thuvien;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MuonTraAdapter extends RecyclerView.Adapter<MuonTraAdapter.ViewHolder> {

    private final List<MuonTraFull> list;
    private final Context context;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(MuonTraFull item);
    }

    public MuonTraAdapter(Context context, List<MuonTraFull> list, OnItemClickListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMaPhieu, tvMaThe, tvNgayMuon, tvHanTra, tvMaSach, tvNgayTra, tvSoTienCoc, tvDaHoanTien;

        public ViewHolder(View view) {
            super(view);
            tvMaPhieu = view.findViewById(R.id.tvMaPhieu);
            tvMaThe = view.findViewById(R.id.tvMaThe);
            tvNgayMuon = view.findViewById(R.id.tvNgayMuon);
            tvHanTra = view.findViewById(R.id.tvHanTra);
            tvMaSach = view.findViewById(R.id.tvMaSach);
            tvNgayTra = view.findViewById(R.id.tvNgayTra);
            tvSoTienCoc = view.findViewById(R.id.tvSoTienCoc);
            tvDaHoanTien = view.findViewById(R.id.tvDaHoanTien);
        }

        public void bind(MuonTraFull item, OnItemClickListener listener) {
            tvMaPhieu.setText("Mã phiếu: " + item.maPhieu);
            tvMaThe.setText("Mã thẻ: " + item.maThe);
            tvNgayMuon.setText("Ngày mượn: " + item.ngayMuon);
            tvHanTra.setText("Hạn trả: " + item.hanTra);
            tvMaSach.setText("Mã sách: " + item.maSach);
            tvNgayTra.setText("Ngày trả: " + item.ngayTra);
            tvSoTienCoc.setText("Số tiền cọc: " + item.soTienCoc);
            tvDaHoanTien.setText("Đã hoàn tiền: " + (item.daHoanTien == 1 ? "✔" : "✘"));

            itemView.setOnClickListener(v -> listener.onItemClick(item));
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_muon_tra, parent, false);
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

