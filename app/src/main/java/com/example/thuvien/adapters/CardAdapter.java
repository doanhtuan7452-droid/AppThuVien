package com.example.thuvien.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.TheThuVien;

import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.CardViewHolder> {
    private List<TheThuVien> list;
    private Context context;
    private OnItemActionListener listener;

    public interface OnItemActionListener {
        void onEdit(TheThuVien account);
        void onLock(TheThuVien account);
    }

    public CardAdapter(Context context, List<TheThuVien> list, OnItemActionListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.card_item, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        TheThuVien item = list.get(position);
        holder.txtMaThe.setText("Ma the: " + item.getMaThe());
        holder.txtHoTen.setText("Ho ten: " + item.getHoTen());
        holder.txtTrangThai.setText("Trang thai: " + item.getTrangThai());

        holder.btnSua.setOnClickListener(v -> listener.onEdit(item));
        holder.btnKhoa.setOnClickListener(v -> listener.onLock(item));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void setList(List<TheThuVien> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    public static class CardViewHolder extends RecyclerView.ViewHolder {
        TextView txtMaThe, txtHoTen, txtTrangThai;
        Button btnSua, btnKhoa;

        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            txtMaThe = itemView.findViewById(R.id.txtMaThe);
            txtHoTen = itemView.findViewById(R.id.txtHoTen);
            txtTrangThai = itemView.findViewById(R.id.txtTrangThai);
            btnSua = itemView.findViewById(R.id.btnSua);
            btnKhoa = itemView.findViewById(R.id.btnKhoa);
        }
    }
}
