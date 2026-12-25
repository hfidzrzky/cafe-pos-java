package com.cafepos.repository;

import com.cafepos.model.menu.MenuItem;

import java.util.List;
import java.util.Optional;

/**
 * Kontrak Repository Pattern untuk akses data katalog menu.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public interface MenuRepository {

    List<MenuItem> findAll();

    Optional<MenuItem> findById(String id);

    List<MenuItem> findByCategory(String category);

    void save(MenuItem item);

    void update(MenuItem item);

    boolean deleteById(String id);
}
