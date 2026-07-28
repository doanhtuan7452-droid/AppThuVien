package com.example.thuvien.models;

import java.io.Serializable;

public class Book implements Serializable {
    private String maSach;
    private String maTua;
    private String trangThai;
    private String viTri;
    private String ghiChu;
    private String ngayNhap;
    private double donGia;

    public Book(String maSach, String maTua, String trangThai, String viTri, String ghiChu, String ngayNhap, double donGia) {
        this.maSach = maSach;
        this.maTua = maTua;
        this.trangThai = trangThai;
        this.viTri = viTri;
        this.ghiChu = ghiChu;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
    }

    // DESIGN PATTERN: Prototype
    // Purpose: Create editable copies without mutating the original object instance.
    // Used in: Book copy workflows and form editing scenarios.
    // Benefit: Avoids accidental side effects before user confirms save.
    public Book copy() {
        return new Builder(this).build();
    }

    // DESIGN PATTERN: Builder
    // Purpose: Build Book objects with readable, incremental field assignment.
    // Used in: AddEditBookActivity when persisting form data.
    // Benefit: Reduces constructor argument complexity and improves readability.
    public static class Builder {
        private String maSach;
        private String maTua;
        private String trangThai;
        private String viTri;
        private String ghiChu;
        private String ngayNhap;
        private double donGia;

        public Builder() {
        }

        public Builder(Book source) {
            if (source != null) {
                this.maSach = source.maSach;
                this.maTua = source.maTua;
                this.trangThai = source.trangThai;
                this.viTri = source.viTri;
                this.ghiChu = source.ghiChu;
                this.ngayNhap = source.ngayNhap;
                this.donGia = source.donGia;
            }
        }

        public Builder maSach(String value) {
            this.maSach = value;
            return this;
        }

        public Builder maTua(String value) {
            this.maTua = value;
            return this;
        }

        public Builder trangThai(String value) {
            this.trangThai = value;
            return this;
        }

        public Builder viTri(String value) {
            this.viTri = value;
            return this;
        }

        public Builder ghiChu(String value) {
            this.ghiChu = value;
            return this;
        }

        public Builder ngayNhap(String value) {
            this.ngayNhap = value;
            return this;
        }

        public Builder donGia(double value) {
            this.donGia = value;
            return this;
        }

        public Book build() {
            return new Book(maSach, maTua, trangThai, viTri, ghiChu, ngayNhap, donGia);
        }
    }

    // Getter & Setter
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getMaTua() { return maTua; }
    public void setMaTua(String maTua) { this.maTua = maTua; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public String getViTri() { return viTri; }
    public void setViTri(String viTri) { this.viTri = viTri; }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }

    public String getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(String ngayNhap) { this.ngayNhap = ngayNhap; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
