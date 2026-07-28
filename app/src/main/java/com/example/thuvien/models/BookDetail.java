package com.example.thuvien.models;

public class BookDetail {
    private String maSach, tieuDe, moTa, ngonNgu, nhaXuatBan, tacGia, hinhAnh, trangThai, viTri;
    private int soTrang, namXuatBan;
    private double donGia;
    public BookDetail(String maSach, String tieuDe, String moTa, String ngonNgu,
                      String nhaXuatBan, int soTrang, int namXuatBan,
                      String tacGia, String hinhAnh,
                      String trangThai, String viTri, double donGia) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.moTa = moTa;
        this.ngonNgu = ngonNgu;
        this.nhaXuatBan = nhaXuatBan;
        this.soTrang = soTrang;
        this.namXuatBan = namXuatBan;
        this.tacGia = tacGia;
        this.hinhAnh = hinhAnh;
        this.trangThai = trangThai;
        this.viTri = viTri;
        this.donGia = donGia;
    }

    public String getMaSach() { return maSach; }
    public String getTieuDe() { return tieuDe; }
    public String getMoTa() { return moTa; }
    public String getNgonNgu() { return ngonNgu; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public int getSoTrang() { return soTrang; }
    public int getNamXuatBan() { return namXuatBan; }
    public String getTacGia() { return tacGia; }
    public String getHinhAnh() { return hinhAnh; }
    public String getTrangThai() { return trangThai; }
    public String getViTri() { return viTri; }
    public double getDonGia() { return donGia; }
}
