package com.cafepos.service;

import com.cafepos.exception.UnauthorizedAccessException;
import com.cafepos.model.menu.MenuItem;
import com.cafepos.repository.MenuRepository;

import java.util.List;

/**
 * Orkestrasi katalog menu, pencarian, filter kategori, dan mutasi stok/harga (Manager).
 * Ownership: Anggota 2 (Domain Menu & Katalog).
 */
public class MenuService {

    private final MenuRepository menuRepository;
    private final AuthService authService;

    public MenuService(MenuRepository menuRepository, AuthService authService) {
        this.menuRepository = menuRepository;
        this.authService = authService;
    }

    public List<MenuItem> listAvailableMenu() {
        // TODO - Anggota 2: kembalikan daftar menu aktif
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.listAvailableMenu()");
    }

    public List<MenuItem> filterByCategory(String category) {
        // TODO - Anggota 2: panggil menuRepository.findByCategory(category)
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.filterByCategory()");
    }

    public List<MenuItem> searchMenu(String keyword) {
        // TODO - Anggota 2: cari menu berdasarkan kata kunci nama (case-insensitive)
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.searchMenu()");
    }

    public void addMenu(MenuItem item) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 2: simpan item baru ke menuRepository
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.addMenu()");
    }

    public void updatePrice(String menuId, long newPrice) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 2: validasi harga >= 0, perbarui item di menuRepository
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.updatePrice()");
    }

    public void restockMenu(String menuId, int qty) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 2: panggil item.restock(qty) dan menuRepository.update(item)
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.restockMenu()");
    }

    public boolean deleteMenu(String menuId) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 2: nonaktifkan atau hapus menu melalui menuRepository
        throw new UnsupportedOperationException("TODO - Anggota 2: implement MenuService.deleteMenu()");
    }

    protected MenuRepository getMenuRepository() {
        return menuRepository;
    }
}
