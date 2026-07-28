package com.example.thuvien.commands;

import com.example.thuvien.services.LibraryServiceFacade;
import com.example.thuvien.models.MuonTra;

public class MuonTraSaveCommand implements LibraryCommand {

    private final LibraryServiceFacade facade;
    private final boolean isEditing;
    private final MuonTra muonTra;
    private final String maSach;
    private final String ngayTra;
    private final double soTienCoc;
    private final int daHoanTien;

    public MuonTraSaveCommand(
            LibraryServiceFacade facade,
            boolean isEditing,
            MuonTra muonTra,
            String maSach,
            String ngayTra,
            double soTienCoc,
            int daHoanTien
    ) {
        this.facade = facade;
        this.isEditing = isEditing;
        this.muonTra = muonTra;
        this.maSach = maSach;
        this.ngayTra = ngayTra;
        this.soTienCoc = soTienCoc;
        this.daHoanTien = daHoanTien;
    }

    @Override
    public boolean execute() {
        if (isEditing) {
            return facade.updateMuonTraRecord(muonTra, maSach, ngayTra, soTienCoc, daHoanTien);
        }
        return facade.insertMuonTra(muonTra, maSach, ngayTra, soTienCoc, daHoanTien);
    }
}
