package com.example.thuvien.models;

public class XuPhat {
    private int maPhat;
    private int maChiTiet;
    private String lyDo;
    private double soTienPhat;
    private String ngayPhat;

    public XuPhat(int maPhat, int maChiTiet, String lyDo, double soTienPhat, String ngayPhat) {
        this.maPhat = maPhat;
        this.maChiTiet = maChiTiet;
        this.lyDo = lyDo;
        this.soTienPhat = soTienPhat;
        this.ngayPhat = ngayPhat;
    }

    // Getters & Setters
    public int getMaPhat() { return maPhat; }
    public int getMaChiTiet() { return maChiTiet; }
    public String getLyDo() { return lyDo; }
    public double getSoTienPhat() { return soTienPhat; }
    public String getNgayPhat() { return ngayPhat; }
}
