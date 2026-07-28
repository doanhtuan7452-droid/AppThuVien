package com.example.thuvien.session;

public class AdminSessionUser implements SessionUser {

    private final String user;

    public AdminSessionUser(String user) {
        this.user = user;
    }

    @Override
    public String getRole() {
        return SessionManager.ROLE_ADMIN;
    }

    @Override
    public String getUser() {
        return user;
    }

    @Override
    public boolean isLoggedIn() {
        return true;
    }

    @Override
    public boolean isAdmin() {
        return true;
    }

    @Override
    public boolean isStudent() {
        return false;
    }
}
