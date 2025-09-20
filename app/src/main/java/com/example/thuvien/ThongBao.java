package com.example.thuvien;

public class ThongBao {
    private static String tieuDe;
    private String noiDung;
    private String ngay;

    public ThongBao(String tieuDe, String noiDung, String ngay) {
        this.tieuDe = tieuDe;
        this.noiDung = noiDung;
        this.ngay = ngay;
    }

    public static String getTieuDe() { return tieuDe; }
    public String getNoiDung() { return noiDung; }
    public String getNgay() { return ngay; }
}
