package com.example.thuvien.models;

public class BookDisplay {
    private String maSach, tuaSach, tacGia, hinhAnh;

    public BookDisplay(String maSach, String tuaSach, String tacGia, String hinhAnh) {
        this.maSach = maSach;
        this.tuaSach = tuaSach;
        this.tacGia = tacGia;
        this.hinhAnh = hinhAnh;
    }

    public String getMaSach() { return maSach; }
    public String getTuaSach() { return tuaSach; }
    public String getTacGia() { return tacGia; }
    public String getHinhAnh() { return hinhAnh; }
}

