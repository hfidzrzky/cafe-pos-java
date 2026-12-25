package com.cafepos.model.user;

import com.cafepos.model.enums.UserRole;

/**
 * Akun manager: memiliki akses penuh kelola menu, stok, dan laporan.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class Manager extends User {

    public Manager(String id, String name, String username, String passwordHash) {
        super(id, name, username, passwordHash, UserRole.MANAGER);
    }

    @Override
    public boolean canManageMenu() {
        return true;
    }

    @Override
    public boolean canViewReports() {
        return true;
    }
}
