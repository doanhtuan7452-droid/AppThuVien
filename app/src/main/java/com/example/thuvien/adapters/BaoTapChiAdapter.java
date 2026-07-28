package com.example.thuvien.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.BaoTapChi;

import java.util.List;

public class BaoTapChiAdapter extends RecyclerView.Adapter<BaoTapChiAdapter.BaoViewHolder> {

    private final List<BaoTapChi> baoList;

    public BaoTapChiAdapter(List<BaoTapChi> baoList) {
        this.baoList = baoList;
    }

    @NonNull
    @Override
    public BaoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bao_tap_chi, parent, false);
        return new BaoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BaoViewHolder holder, int position) {
        BaoTapChi bao = baoList.get(position);
        holder.tvTenBao.setText(bao.getTenBao());
        holder.tvSoBao.setText(bao.getSoBao());
        holder.tvNgayXuatBan.setText(bao.getNgayXuatBan());
    }

    @Override
    public int getItemCount() {
        return baoList.size();
    }

    public static class BaoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenBao, tvSoBao, tvNgayXuatBan;

        public BaoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenBao = itemView.findViewById(R.id.tvTenBao);
            tvSoBao = itemView.findViewById(R.id.tvSoBao);
            tvNgayXuatBan = itemView.findViewById(R.id.tvNgayXuatBan);
        }
    }
}
