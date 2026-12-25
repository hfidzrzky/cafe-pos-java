package com.cafepos.model.user;

import com.cafepos.model.enums.UserRole;

/**
 * Abstract base class untuk akun pengguna aplikasi Cafe POS.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public abstract class User {

    private final String id;
    private String name;
    private final String username;
    private String passwordHash;
    private final UserRole role;

    protected User(String id, String name, String username, String passwordHash, UserRole role) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("User ID tidak boleh kosong.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama user tidak boleh kosong.");
        }
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username tidak boleh kosong.");
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash tidak boleh kosong.");
        }
        if (role == null) {
            throw new IllegalArgumentException("Role user tidak boleh null.");
        }
        this.id = id;
        this.name = name;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public abstract boolean canManageMenu();

    public abstract boolean canViewReports();

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama user tidak boleh kosong.");
        }
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash tidak boleh kosong.");
        }
        this.passwordHash = passwordHash;
    }

    public UserRole getRole() {
        return role;
    }

    @Override
    public String toString() {
        return String.format("%s (%s - %s)", name, username, role);
    }
}
