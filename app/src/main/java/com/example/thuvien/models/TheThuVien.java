package com.example.thuvien.models;

public class TheThuVien {
    private String maThe, mssv, hoTen, email, soDienThoai, lop, khoa, trangThai;

    public TheThuVien(String maThe, String mssv, String hoTen, String email,
                      String soDienThoai, String lop, String khoa, String trangThai) {
        this.maThe = maThe;
        this.mssv = mssv;
        this.hoTen = hoTen;
        this.email = email;
        this.soDienThoai = soDienThoai;
        this.lop = lop;
        this.khoa = khoa;
        this.trangThai = trangThai;
    }

    // Getter + Setter...
    public String getMaThe() { return maThe; }
    public String getMssv() { return mssv; }
    public String getHoTen() { return hoTen; }
    public String getEmail() { return email; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getLop() { return lop; }
    public String getKhoa() { return khoa; }
    public String getTrangThai() { return trangThai; }

    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public void setEmail(String email) { this.email = email; }
    public void setSoDienThoai(String soDienThoai) { this.soDienThoai = soDienThoai; }
    public void setLop(String lop) { this.lop = lop; }
    public void setKhoa(String khoa) { this.khoa = khoa; }
}