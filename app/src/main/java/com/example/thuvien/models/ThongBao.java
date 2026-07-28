package com.example.thuvien.models;

import java.util.UUID;

public class ThongBao {
    private final String id;
    private final String tieuDe;
    private final String noiDung;
    private final String ngay;

    public ThongBao(String tieuDe, String noiDung, String ngay) {
        this(UUID.randomUUID().toString(), tieuDe, noiDung, ngay);
    }

    public ThongBao(String id, String tieuDe, String noiDung, String ngay) {
        this.id = id;
        this.tieuDe = tieuDe;
        this.noiDung = noiDung;
        this.ngay = ngay;
    }

    public String getId() {
        return id;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public String getNgay() {
        return ngay;
    }
}
