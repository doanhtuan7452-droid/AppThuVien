package com.example.thuvien;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ActivityLogAdapter extends RecyclerView.Adapter<ActivityLogAdapter.ViewHolder> {
    private List<ActivityLog> logList;

    public ActivityLogAdapter(List<ActivityLog> logList) {
        this.logList = logList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNguoiDung, tvBang, tvLoai, tvNoiDung, tvThoiGian;

        public ViewHolder(View v) {
            super(v);
            tvNguoiDung = v.findViewById(R.id.tvNguoiDung);
            tvBang = v.findViewById(R.id.tvBang);
            tvLoai = v.findViewById(R.id.tvLoai);
            tvNoiDung = v.findViewById(R.id.tvNoiDung);
            tvThoiGian = v.findViewById(R.id.tvThoiGian);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_activity_log, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ActivityLog log = logList.get(position);
        holder.tvNguoiDung.setText("👤 " + log.getTenDangNhap());
        holder.tvBang.setText("📘 Bảng: " + log.getBang());
        holder.tvLoai.setText("🔧 Hành động: " + log.getLoaiHanhDong());
        holder.tvNoiDung.setText("📄 Chi tiết: " + log.getNoiDung());
        holder.tvThoiGian.setText("🕒 Thời gian: " + log.getThoiGian());
    }

    @Override
    public int getItemCount() {
        return logList.size();
    }
}

