package com.cafepos.repository;

import com.cafepos.model.user.User;

import java.util.List;
import java.util.Optional;

/**
 * Kontrak Repository Pattern untuk akses data akun pengguna.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public interface UserRepository {

    Optional<User> findByUsername(String username);

    List<User> findAll();

    void save(User user);
}
