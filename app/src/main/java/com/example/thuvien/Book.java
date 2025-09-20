package com.example.thuvien;

import java.io.Serializable;

public class Book implements Serializable {
    private String maSach;
    private String maTua;
    private String trangThai;
    private String viTri;
    private String ghiChu;
    private String ngayNhap;
    private double donGia;

    public Book(String maSach, String maTua, String trangThai, String viTri, String ghiChu, String ngayNhap, double donGia) {
        this.maSach = maSach;
        this.maTua = maTua;
        this.trangThai = trangThai;
        this.viTri = viTri;
        this.ghiChu = ghiChu;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
    }

    // Getter & Setter
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getMaTua() { return maTua; }
    public void setMaTua(String maTua) { this.maTua = maTua; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public String getViTri() { return viTri; }
    public void setViTri(String viTri) { this.viTri = viTri; }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
