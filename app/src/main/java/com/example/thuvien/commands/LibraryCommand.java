package com.example.thuvien.commands;

public interface LibraryCommand {

    // DESIGN PATTERN: Command
    // Purpose: Encapsulate a user action (save/delete) into an executable object.
    // Used in: MuonTraActivity, XuPhatActivity
    // Benefit: Reduces conditional branching in Activities and keeps actions testable.
    boolean execute();
}
