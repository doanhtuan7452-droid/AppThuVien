package com.example.thuvien.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuvien.R;
import com.example.thuvien.models.Admin;

import java.util.List;

public class AdminAdapter extends RecyclerView.Adapter<AdminAdapter.AdminViewHolder> {
    private List<Admin> adminList;
    private OnAdminClickListener listener;

    public interface OnAdminClickListener {
        void onEdit(Admin admin);
        void onDelete(Admin admin);
    }

    public AdminAdapter(List<Admin> adminList, OnAdminClickListener listener) {
        this.adminList = adminList;
        this.listener = listener;
    }

    public static class AdminViewHolder extends RecyclerView.ViewHolder {
        TextView txtTenDangNhap, txtHoTen, txtVaiTro;
        ImageButton btnEdit, btnDelete;

        public AdminViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTenDangNhap = itemView.findViewById(R.id.txtTenDangNhap);
            txtHoTen = itemView.findViewById(R.id.txtHoTen);
            txtVaiTro = itemView.findViewById(R.id.txtVaiTro);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public AdminViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin, parent, false);
        return new AdminViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminViewHolder holder, int position) {
        Admin admin = adminList.get(position);
        holder.txtTenDangNhap.setText("Ten: " + admin.getTenDangNhap());
        holder.txtHoTen.setText("Ho ten: " + admin.getHoTen());
        holder.txtVaiTro.setText("Vai tro: " + admin.getVaiTro());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(admin));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(admin));
    }

    @Override
    public int getItemCount() {
        return adminList.size();
    }
}
