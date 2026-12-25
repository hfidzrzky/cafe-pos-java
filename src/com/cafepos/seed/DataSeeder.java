package com.cafepos.seed;

import com.cafepos.repository.MenuRepository;
import com.cafepos.repository.UserRepository;

/**
 * Mengisi data awal demo (akun kasir/manager, menu kopi, makanan ringan)
 * hanya ketika repository masih kosong.
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class DataSeeder {

    private final UserRepository userRepository;
    private final MenuRepository menuRepository;

    public DataSeeder(UserRepository userRepository, MenuRepository menuRepository) {
        this.userRepository = userRepository;
        this.menuRepository = menuRepository;
    }

    public void seedIfEmpty() {
        // TODO - Anggota 1: seed akun demo (kasir/kasir123, manager/manager123 via AuthService.hashPassword)
        // dan katalog awal DrinkItem/FoodItem ketika repository belum memiliki data.
    }

    protected UserRepository getUserRepository() {
        return userRepository;
    }

    protected MenuRepository getMenuRepository() {
        return menuRepository;
    }
}
