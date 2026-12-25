package com.cafepos.model.user;

import com.cafepos.model.enums.UserRole;

/**
 * Akun kasir: hanya memiliki akses operasional transaksi penjualan.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class Cashier extends User {

    public Cashier(String id, String name, String username, String passwordHash) {
        super(id, name, username, passwordHash, UserRole.CASHIER);
    }

    @Override
    public boolean canManageMenu() {
        return false;
    }

    @Override
    public boolean canViewReports() {
        return false;
    }
}
