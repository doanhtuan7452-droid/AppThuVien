package com.example.thuvien.commands;

import com.example.thuvien.services.LibraryServiceFacade;

public class XuPhatDeleteCommand implements LibraryCommand {

    private final LibraryServiceFacade facade;
    private final int maPhat;

    public XuPhatDeleteCommand(LibraryServiceFacade facade, int maPhat) {
        this.facade = facade;
        this.maPhat = maPhat;
    }

    @Override
    public boolean execute() {
        return facade.deleteXuPhat(maPhat);
    }
}
