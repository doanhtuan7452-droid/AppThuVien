package com.example.thuvien.session;

public class StudentSessionUser implements SessionUser {

    private final String user;

    public StudentSessionUser(String user) {
        this.user = user;
    }

    @Override
    public String getRole() {
        return SessionManager.ROLE_STUDENT;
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
        return false;
    }

    @Override
    public boolean isStudent() {
        return true;
    }
}
