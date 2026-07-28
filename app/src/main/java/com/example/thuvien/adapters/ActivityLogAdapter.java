package com.example.thuvien.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.ActivityLog;

import java.util.List;

public class ActivityLogAdapter extends RecyclerView.Adapter<ActivityLogAdapter.ViewHolder> {
    private final List<ActivityLog> logList;

    public ActivityLogAdapter(List<ActivityLog> logList) {
        this.logList = logList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNguoiDung;
        TextView tvBang;
        TextView tvLoai;
        TextView tvNoiDung;
        TextView tvThoiGian;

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
        String nguoiDung = safe(log.getTenDangNhap());
        if (nguoiDung.isEmpty()) {
            nguoiDung = "He thong";
        }

        holder.tvNguoiDung.setText("\uD83D\uDC64 " + nguoiDung);
        holder.tvBang.setText("\uD83D\uDCD8 Bang: " + safe(log.getBang()));
        holder.tvLoai.setText("\uD83D\uDD27 Hanh dong: " + safe(log.getLoaiHanhDong()));
        holder.tvNoiDung.setText("\uD83D\uDCC4 Chi tiet: " + safe(log.getNoiDung()));
        holder.tvThoiGian.setText("\uD83D\uDD52 Thoi gian: " + safe(log.getThoiGian()));
    }

    @Override
    public int getItemCount() {
        return logList.size();
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
