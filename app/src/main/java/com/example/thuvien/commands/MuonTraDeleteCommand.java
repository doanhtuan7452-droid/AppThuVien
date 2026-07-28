package com.example.thuvien.commands;

import com.example.thuvien.services.LibraryServiceFacade;

public class MuonTraDeleteCommand implements LibraryCommand {

    private final LibraryServiceFacade facade;
    private final String maPhieu;

    public MuonTraDeleteCommand(LibraryServiceFacade facade, String maPhieu) {
        this.facade = facade;
        this.maPhieu = maPhieu;
    }

    @Override
    public boolean execute() {
        return facade.deleteMuonTra(maPhieu);
    }
}
