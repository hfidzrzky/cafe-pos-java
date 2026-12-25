package com.cafepos.service;

import com.cafepos.exception.UnauthorizedAccessException;
import com.cafepos.model.user.User;
import com.cafepos.repository.UserRepository;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Orkestrasi autentikasi dan kontrol akses berbasis role.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class AuthService {

    private final UserRepository userRepository;
    private User currentUser;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String plainPassword) {
        // TODO - Anggota 5: lookup username, cocokkan hashPassword(plainPassword), set currentUser
        throw new UnsupportedOperationException("TODO - Anggota 5: implement AuthService.login()");
    }

    public void logout() {
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void requireManagerRole() throws UnauthorizedAccessException {
        if (currentUser == null || !currentUser.canManageMenu()) {
            throw new UnauthorizedAccessException("Akses ditolak: fitur ini hanya untuk Manager.");
        }
    }

    public static String hashPassword(String plainPassword) {
        if (plainPassword == null) {
            throw new IllegalArgumentException("Password tidak boleh null.");
        }
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encoded = digest.digest(plainPassword.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(encoded.length * 2);
            for (byte b : encoded) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritma SHA-256 tidak tersedia di JVM.", e);
        }
    }

    protected UserRepository getUserRepository() {
        return userRepository;
    }
}
