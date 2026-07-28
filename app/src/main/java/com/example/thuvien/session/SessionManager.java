package com.example.thuvien.session;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;

import com.example.thuvien.database.LibraryDatabase;
import com.example.thuvien.database.LibraryDatabaseProvider;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public final class SessionManager {

    private static final String PREF_NAME = "LoginPrefs";
    private static final String KEY_ROLE = "role";
    private static final String KEY_USER = "user";

    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_STUDENT = "student";
    public static final String ROLE_GUEST = "guest";

    // DESIGN PATTERN: Observer
    // Purpose: Notify interested UI components when session state changes.
    // Used in: TaiKhoanFragment and any future session-aware screens.
    // Benefit: Avoids hard-coded direct dependencies between login/logout events and UI updates.
    private static final Set<SessionObserver> OBSERVERS = new CopyOnWriteArraySet<>();

    private SessionManager() {
        // Utility class
    }

    public static void saveSession(Context context, String role, String user) {
        SharedPreferences.Editor editor = getPreferences(context).edit();
        editor.putString(KEY_ROLE, role);
        editor.putString(KEY_USER, user);
        editor.apply();
        notifyObservers(getCurrentUser(context));
    }

    public static void clearSession(Context context) {
        SharedPreferences.Editor editor = getPreferences(context).edit();
        editor.clear();
        editor.apply();
        notifyObservers(getCurrentUser(context));
    }

    public static String getRole(Context context) {
        return getPreferences(context).getString(KEY_ROLE, ROLE_GUEST);
    }

    public static String getUser(Context context) {
        return getPreferences(context).getString(KEY_USER, null);
    }

    public static SessionUser getCurrentUser(Context context) {
        return SessionUserFactory.create(getRole(context), getUser(context));
    }

    public static boolean isLoggedIn(Context context) {
        return getCurrentUser(context).isLoggedIn();
    }

    public static boolean isAdmin(Context context) {
        return getCurrentUser(context).isAdmin();
    }

    public static boolean isStudent(Context context) {
        return getCurrentUser(context).isStudent();
    }

    public static boolean requireAdmin(Activity activity) {
        if (isAdmin(activity)) {
            return true;
        }

        Toast.makeText(activity, "Ban khong co quyen truy cap chuc nang nay", Toast.LENGTH_SHORT).show();
        activity.finish();
        return false;
    }

    public static boolean requireLogin(Activity activity) {
        if (isLoggedIn(activity)) {
            return true;
        }

        Toast.makeText(activity, "Vui long dang nhap truoc khi su dung", Toast.LENGTH_SHORT).show();
        activity.finish();
        return false;
    }

    public static void syncAuditSession(Context context, String adminUsername) {
        LibraryDatabase helper = LibraryDatabaseProvider.getInstance(context.getApplicationContext());
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            db.execSQL("DELETE FROM Session");
            if (adminUsername != null && !adminUsername.trim().isEmpty()) {
                db.execSQL("INSERT INTO Session (TenDangNhap) VALUES (?)", new Object[]{adminUsername.trim()});
            }
        } finally {
            db.close();
        }
    }

    public static void registerObserver(SessionObserver observer) {
        if (observer != null) {
            OBSERVERS.add(observer);
        }
    }

    public static void unregisterObserver(SessionObserver observer) {
        if (observer != null) {
            OBSERVERS.remove(observer);
        }
    }

    private static void notifyObservers(SessionUser sessionUser) {
        for (SessionObserver observer : OBSERVERS) {
            observer.onSessionChanged(sessionUser);
        }
    }

    private static SharedPreferences getPreferences(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
}
