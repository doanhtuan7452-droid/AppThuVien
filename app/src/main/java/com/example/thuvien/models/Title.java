package com.example.thuvien.models;

import java.io.Serializable;

public class Title implements Serializable {
    private String maTua;
    private String tieuDe;
    private String nhaXuatBan;
    private int namXuatBan;
    private String moTa;
    private String ngonNgu;
    private int soTrang;
    private String hinhAnh;

    public Title(String maTua, String tieuDe, String nhaXuatBan, int namXuatBan,
                 String moTa, String ngonNgu, int soTrang, String hinhAnh) {
        this.maTua = maTua;
        this.tieuDe = tieuDe;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.moTa = moTa;
        this.ngonNgu = ngonNgu;
        this.soTrang = soTrang;
        this.hinhAnh = hinhAnh;
    }

    // Getters and Setters
    public String getMaTua() { return maTua; }
    public void setMaTua(String maTua) { this.maTua = maTua; }

    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) { this.namXuatBan = namXuatBan; }

    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }

    public String getNgonNgu() { return ngonNgu; }
    public void setNgonNgu(String ngonNgu) { this.ngonNgu = ngonNgu; }

    public int getSoTrang() { return soTrang; }
    public void setSoTrang(int soTrang) { this.soTrang = soTrang; }

    public String getHinhAnh() { return hinhAnh; }
    public void setHinhAnh(String hinhAnh) { this.hinhAnh = hinhAnh; }
}