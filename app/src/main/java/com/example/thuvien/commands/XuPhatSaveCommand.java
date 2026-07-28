package com.example.thuvien.commands;

import com.example.thuvien.services.LibraryServiceFacade;

public class XuPhatSaveCommand implements LibraryCommand {

    private final LibraryServiceFacade facade;
    private final int selectedMaPhat;
    private final String maPhieu;
    private final String lyDo;
    private final double soTien;

    public XuPhatSaveCommand(LibraryServiceFacade facade, int selectedMaPhat, String maPhieu, String lyDo, double soTien) {
        this.facade = facade;
        this.selectedMaPhat = selectedMaPhat;
        this.maPhieu = maPhieu;
        this.lyDo = lyDo;
        this.soTien = soTien;
    }

    @Override
    public boolean execute() {
        if (selectedMaPhat == -1) {
            return facade.addXuPhatByMaPhieu(maPhieu, lyDo, soTien);
        }
        return facade.updateXuPhat(selectedMaPhat, lyDo, soTien);
    }
}
