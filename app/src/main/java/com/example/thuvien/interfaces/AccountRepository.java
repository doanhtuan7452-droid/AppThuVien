package com.example.thuvien.interfaces;

import com.example.thuvien.models.Admin;
import com.example.thuvien.models.TheThuVien;

import java.util.List;

public interface AccountRepository {
    boolean addAdmin(Admin admin);

    boolean updateAdmin(Admin admin);

    boolean deleteAdmin(String tenDangNhap);

    List<Admin> getAllAdmins();

    Admin getAdminByUsername(String tenDangNhap);

    boolean checkLogin(String tenDangNhap, String matKhau);

    boolean addAccount(TheThuVien account);

    boolean updateAccount(TheThuVien account);

    boolean disableAccount(String maThe);

    List<TheThuVien> getAllAccounts();

    boolean isAccountExists(String maThe);

    boolean isAccountActive(String maThe);
}
