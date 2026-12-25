package com.cafepos.repository;

import com.cafepos.model.menu.MenuItem;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Cache in-memory katalog menu yang disinkronkan ke data/menu.csv.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class InMemoryMenuRepository implements MenuRepository {

    private final Map<String, MenuItem> storage = new LinkedHashMap<>();
    private final Path csvPath;
    private final FileStorageHelper storageHelper;

    public InMemoryMenuRepository(Path csvPath, FileStorageHelper storageHelper) {
        this.csvPath = csvPath;
        this.storageHelper = storageHelper;
    }

    public void loadFromCsv() {
        // TODO - Anggota 5: muat data menu dari csvPath menggunakan storageHelper
    }

    public void saveToCsv() {
        // TODO - Anggota 5: simpan seluruh item storage ke csvPath menggunakan storageHelper
    }

    @Override
    public List<MenuItem> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<MenuItem> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<MenuItem> findByCategory(String category) {
        // TODO - Anggota 5: filter DRINK / FOOD
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryMenuRepository.findByCategory()");
    }

    @Override
    public void save(MenuItem item) {
        // TODO - Anggota 5: validasi null, simpan ke storage, panggil saveToCsv()
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryMenuRepository.save()");
    }

    @Override
    public void update(MenuItem item) {
        // TODO - Anggota 5: perbarui item di storage, panggil saveToCsv()
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryMenuRepository.update()");
    }

    @Override
    public boolean deleteById(String id) {
        // TODO - Anggota 5: hapus/nonaktifkan item dan panggil saveToCsv()
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryMenuRepository.deleteById()");
    }

    public Path getCsvPath() {
        return csvPath;
    }

    protected FileStorageHelper getStorageHelper() {
        return storageHelper;
    }
}
