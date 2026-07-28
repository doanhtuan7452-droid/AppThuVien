package com.example.thuvien.interfaces;

import com.example.thuvien.models.XuPhat;

import java.util.List;

public interface FineRepository {
    boolean addXuPhat(int maChiTiet, String lyDo, double soTien);

    boolean addXuPhatByMaPhieu(String maPhieu, String lyDo, double soTien);

    boolean updateXuPhat(int maPhat, String lyDo, double soTien);

    boolean deleteXuPhat(int maPhat);

    List<XuPhat> getAllXuPhat();

    String getMaPhieuByMaChiTiet(int maChiTiet);
}
