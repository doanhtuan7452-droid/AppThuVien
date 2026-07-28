package com.example.thuvien.models;

public class ActivityLog {
    private int maHoatDong;
    private String tenDangNhap;
    private String bang;
    private String loaiHanhDong;
    private String noiDung;
    private String thoiGian;

    public ActivityLog(int maHoatDong, String tenDangNhap, String bang, String loaiHanhDong, String noiDung, String thoiGian) {
        this.maHoatDong = maHoatDong;
        this.tenDangNhap = tenDangNhap;
        this.bang = bang;
        this.loaiHanhDong = loaiHanhDong;
        this.noiDung = noiDung;
        this.thoiGian = thoiGian;
    }

    public int getMaHoatDong() { return maHoatDong; }
    public String getTenDangNhap() { return tenDangNhap; }
    public String getBang() { return bang; }
    public String getLoaiHanhDong() { return loaiHanhDong; }
    public String getNoiDung() { return noiDung; }
    public String getThoiGian() { return thoiGian; }
}
