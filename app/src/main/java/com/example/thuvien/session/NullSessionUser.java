package com.example.thuvien.session;

public class NullSessionUser implements SessionUser {

    // DESIGN PATTERN: Null Object
    // Purpose: Represent an anonymous/empty session without null checks in consumers.
    // Used in: SessionUserFactory and SessionManager.getCurrentUser
    // Benefit: Simplifies account-role flow and avoids null-pointer risks.
    @Override
    public String getRole() {
        return SessionManager.ROLE_GUEST;
    }

    @Override
    public String getUser() {
        return null;
    }

    @Override
    public boolean isLoggedIn() {
        return false;
    }

    @Override
    public boolean isAdmin() {
        return false;
    }

    @Override
    public boolean isStudent() {
        return false;
    }
}
