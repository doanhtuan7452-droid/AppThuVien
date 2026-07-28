package com.example.thuvien.session;

public interface SessionUser {
    String getRole();

    String getUser();

    boolean isLoggedIn();

    boolean isAdmin();

    boolean isStudent();
}
