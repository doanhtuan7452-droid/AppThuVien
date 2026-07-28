package com.example.thuvien.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.MuonTraFull;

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
        TextView tvMaPhieu;
        TextView tvMaThe;
        TextView tvNgayMuon;
        TextView tvHanTra;
        TextView tvMaSach;
        TextView tvNgayTra;
        TextView tvSoTienCoc;
        TextView tvDaHoanTien;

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
            tvMaPhieu.setText("Ma phieu: " + safe(item.maPhieu));
            tvMaThe.setText("Ma the: " + safe(item.maThe));
            tvNgayMuon.setText("Ngay muon: " + safe(item.ngayMuon));
            tvHanTra.setText("Han tra: " + safe(item.hanTra));
            tvMaSach.setText("Ma sach: " + safe(item.maSach));
            tvNgayTra.setText("Ngay tra: " + safe(item.ngayTra));
            tvSoTienCoc.setText("So tien coc: " + item.soTienCoc);
            tvDaHoanTien.setText("Da hoan tien: " + (item.daHoanTien == 1 ? "Co" : "Chua"));

            itemView.setOnClickListener(v -> listener.onItemClick(item));
        }

        private String safe(String value) {
            return value == null ? "" : value;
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
