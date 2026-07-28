package com.example.thuvien.models;

public class Admin {
    private String tenDangNhap;
    private String matKhau;
    private String hoTen;
    private String vaiTro;

    public Admin(String tenDangNhap, String matKhau, String hoTen, String vaiTro) {
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.vaiTro = vaiTro;
    }

    // DESIGN PATTERN: Prototype
    // Purpose: Duplicate mutable Admin objects before editing.
    // Used in: AdminActivity edit workflow.
    // Benefit: Prevents accidental in-memory mutation of list items before save succeeds.
    public Admin copy() {
        return new Admin(tenDangNhap, matKhau, hoTen, vaiTro);
    }

    public String getTenDangNhap() { return tenDangNhap; }
    public void setTenDangNhap(String tenDangNhap) { this.tenDangNhap = tenDangNhap; }

    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getVaiTro() { return vaiTro; }
    public void setVaiTro(String vaiTro) { this.vaiTro = vaiTro; }
}
