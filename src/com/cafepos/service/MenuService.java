package com.cafepos.service;

import com.cafepos.exception.UnauthorizedAccessException;
import com.cafepos.model.menu.MenuItem;
import com.cafepos.repository.MenuRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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
        List<MenuItem> available = new ArrayList<>();
        for (MenuItem item : menuRepository.findAll()) {
            if (item.isActive()) {
                available.add(item);
            }
        }
        return available;
    }

    public List<MenuItem> filterByCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Kategori menu tidak boleh kosong.");
        }
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menuRepository.findByCategory(category.trim())) {
            if (item.isActive()) {
                result.add(item);
            }
        }
        return result;
    }

    public List<MenuItem> searchMenu(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return listAvailableMenu();
        }
        String normalized = keyword.trim().toLowerCase(Locale.ROOT);
        List<MenuItem> result = new ArrayList<>();
        for (MenuItem item : menuRepository.findAll()) {
            if (item.isActive() && item.getName().toLowerCase(Locale.ROOT).contains(normalized)) {
                result.add(item);
            }
        }
        return result;
    }

    public void addMenu(MenuItem item) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        if (item == null) {
            throw new IllegalArgumentException("Item menu tidak boleh null.");
        }
        menuRepository.save(item);
    }

    public void updatePrice(String menuId, long newPrice) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        if (newPrice < 0L) {
            throw new IllegalArgumentException("Harga menu tidak boleh negatif.");
        }
        MenuItem item = findRequiredMenu(menuId);
        item.setBasePrice(newPrice);
        menuRepository.update(item);
    }

    public void restockMenu(String menuId, int qty) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        if (qty <= 0) {
            throw new IllegalArgumentException("Jumlah restock harus > 0.");
        }
        MenuItem item = findRequiredMenu(menuId);
        item.restock(qty);
        menuRepository.update(item);
    }

    public boolean deleteMenu(String menuId) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        if (menuId == null || menuId.isBlank()) {
            throw new IllegalArgumentException("ID menu tidak boleh kosong.");
        }
        return menuRepository.deleteById(menuId.trim());
    }

    private MenuItem findRequiredMenu(String menuId) {
        if (menuId == null || menuId.isBlank()) {
            throw new IllegalArgumentException("ID menu tidak boleh kosong.");
        }
        return menuRepository.findById(menuId.trim())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Menu dengan ID '" + menuId.trim() + "' tidak ditemukan."));
    }

    protected MenuRepository getMenuRepository() {
        return menuRepository;
    }
}
