package com.example.thuvien.session;

public final class SessionUserFactory {

    private SessionUserFactory() {
    }

    // DESIGN PATTERN: Simple Factory
    // Purpose: Centralize role-based SessionUser object creation.
    // Used in: SessionManager.getCurrentUser
    // Benefit: Keeps role branching in one place and makes session handling extensible.
    public static SessionUser create(String role, String user) {
        if (user == null || user.trim().isEmpty()) {
            return new NullSessionUser();
        }

        if (SessionManager.ROLE_ADMIN.equals(role)) {
            return new AdminSessionUser(user);
        }

        if (SessionManager.ROLE_STUDENT.equals(role)) {
            return new StudentSessionUser(user);
        }

        return new NullSessionUser();
    }
}
