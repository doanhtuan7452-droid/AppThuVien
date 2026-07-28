package com.example.thuvien.models;

public class MuonTraFull {
    public String maPhieu;
    public String maThe;
    public String ngayMuon;
    public String hanTra;

    public int maChiTiet;
    public String maSach;
    public String ngayTra;

    public int maCoc;
    public double soTienCoc;
    public int daHoanTien;

    public MuonTraFull(String maPhieu, String maThe, String ngayMuon, String hanTra,
                       int maChiTiet, String maSach, String ngayTra,
                       int maCoc, double soTienCoc, int daHoanTien) {
        this.maPhieu = maPhieu;
        this.maThe = maThe;
        this.ngayMuon = ngayMuon;
        this.hanTra = hanTra;
        this.maChiTiet = maChiTiet;
        this.maSach = maSach;
        this.ngayTra = ngayTra;
        this.maCoc = maCoc;
        this.soTienCoc = soTienCoc;
        this.daHoanTien = daHoanTien;
    }
}
