package com.example.thuvien.models;

import java.io.Serializable;

public class Author implements Serializable {
    private String maTacGia;
    private String tenTacGia;
    private String quocTich;
    private String ngaySinh;

    public Author(String maTacGia, String tenTacGia, String quocTich, String ngaySinh) {
        this.maTacGia = maTacGia;
        this.tenTacGia = tenTacGia;
        this.quocTich = quocTich;
        this.ngaySinh = ngaySinh;
    }

    // Getters and Setters
    public String getMaTacGia() { return maTacGia; }
    public void setMaTacGia(String maTacGia) { this.maTacGia = maTacGia; }

    public String getTenTacGia() { return tenTacGia; }
    public void setTenTacGia(String tenTacGia) { this.tenTacGia = tenTacGia; }

    public String getQuocTich() { return quocTich; }
    public void setQuocTich(String quocTich) { this.quocTich = quocTich; }

    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) { this.ngaySinh = ngaySinh; }
}