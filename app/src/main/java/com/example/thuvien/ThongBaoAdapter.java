package com.example.thuvien;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ThongBaoAdapter extends RecyclerView.Adapter<ThongBaoAdapter.ThongBaoViewHolder> {

    private List<ThongBao> thongBaoList;

    public ThongBaoAdapter(List<ThongBao> thongBaoList) {
        this.thongBaoList = thongBaoList;
    }

    @NonNull
    @Override
    public ThongBaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_thong_bao, parent, false);
        return new ThongBaoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ThongBaoViewHolder holder, int position) {
        ThongBao tb = thongBaoList.get(position);
        holder.txtTieuDe.setText(tb.getTieuDe());
        holder.txtNgay.setText(tb.getNgay());
        holder.imgIcon.setImageResource(R.drawable.ic_news);
        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, ThongBaoChiTietActivity.class);
            intent.putExtra("tieude", tb.getTieuDe());
            intent.putExtra("noidung", tb.getNoiDung());
            intent.putExtra("ngay", tb.getNgay());
            context.startActivity(intent);
        });

    }


    @Override
    public int getItemCount() {
        return thongBaoList.size();
    }

    public static class ThongBaoViewHolder extends RecyclerView.ViewHolder {
        TextView txtTieuDe, txtNgay;
        ImageView imgIcon;

        public ThongBaoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTieuDe = itemView.findViewById(R.id.txtTieuDe);
            txtNgay = itemView.findViewById(R.id.txtNgay);
            imgIcon = itemView.findViewById(R.id.imgIcon);
        }
    }

}
