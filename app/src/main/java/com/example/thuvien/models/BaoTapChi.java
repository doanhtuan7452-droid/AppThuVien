package com.example.thuvien.models;

public class BaoTapChi {
    private String tenBao;
    private String soBao;
    private String ngayXuatBan;

    public BaoTapChi(String tenBao, String soBao, String ngayXuatBan) {
        this.tenBao = tenBao;
        this.soBao = soBao;
        this.ngayXuatBan = ngayXuatBan;
    }

    public String getTenBao() {
        return tenBao;
    }

    public String getSoBao() {
        return soBao;
    }

    public String getNgayXuatBan() {
        return ngayXuatBan;
    }
}
