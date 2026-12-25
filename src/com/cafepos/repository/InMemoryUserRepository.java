package com.cafepos.repository;

import com.cafepos.model.user.User;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Cache in-memory akun pengguna yang disinkronkan ke data/users.csv.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class InMemoryUserRepository implements UserRepository {

    private final Map<String, User> storageByUsername = new LinkedHashMap<>();
    private final Path csvPath;
    private final FileStorageHelper storageHelper;

    public InMemoryUserRepository(Path csvPath, FileStorageHelper storageHelper) {
        this.csvPath = csvPath;
        this.storageHelper = storageHelper;
    }

    public void loadFromCsv() {
        // TODO - Anggota 5: muat user dari csvPath menggunakan storageHelper
    }

    public void saveToCsv() {
        // TODO - Anggota 5: simpan seluruh user ke csvPath menggunakan storageHelper
    }

    @Override
    public Optional<User> findByUsername(String username) {
        if (username == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(storageByUsername.get(username.trim().toLowerCase()));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storageByUsername.values());
    }

    @Override
    public void save(User user) {
        // TODO - Anggota 5: simpan user ke storageByUsername (lowercase key) dan panggil saveToCsv()
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryUserRepository.save()");
    }

    public Path getCsvPath() {
        return csvPath;
    }

    protected FileStorageHelper getStorageHelper() {
        return storageHelper;
    }
}
