package com.example.thuvien.services;

import android.content.Intent;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.thuvien.session.SessionManager;

public class AdminActionProxy {

    private final Fragment fragment;

    // DESIGN PATTERN: Proxy
    // Purpose: Guard admin-only navigation behind a dedicated access-control proxy.
    // Used in: ChucNangFragment
    // Benefit: Keeps authorization checks centralized for admin-only actions.
    public AdminActionProxy(Fragment fragment) {
        this.fragment = fragment;
    }

    public void launch(Class<?> destination) {
        if (!SessionManager.isAdmin(fragment.requireContext())) {
            Toast.makeText(fragment.requireContext(), "Ban khong co quyen truy cap", Toast.LENGTH_SHORT).show();
            return;
        }
        fragment.startActivity(new Intent(fragment.requireContext(), destination));
    }
}
