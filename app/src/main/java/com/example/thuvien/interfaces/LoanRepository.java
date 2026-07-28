package com.example.thuvien.interfaces;

import com.example.thuvien.models.MuonTra;
import com.example.thuvien.models.MuonTraFull;

import java.util.List;

public interface LoanRepository {
    boolean insertMuonTra(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien);

    List<MuonTraFull> getAllMuonTraFull();

    int getMaChiTietByMaPhieu(String maPhieu);

    boolean updateMuonTraRecord(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien);

    boolean updateMuonTra(MuonTra muonTra);

    boolean updateChiTiet(String maPhieu, String maSach, String ngayTra);

    boolean updateTienCoc(int maChiTiet, double soTienCoc, int daHoanTien);

    boolean deleteMuonTra(String maPhieu);
}
