package com.cafepos.seed;

import com.cafepos.model.enums.DrinkSize;
import com.cafepos.model.enums.Temperature;
import com.cafepos.model.menu.DrinkItem;
import com.cafepos.model.menu.FoodItem;
import com.cafepos.model.menu.MenuItem;
import com.cafepos.model.user.Cashier;
import com.cafepos.model.user.Manager;
import com.cafepos.model.user.User;
import com.cafepos.repository.MenuRepository;
import com.cafepos.repository.UserRepository;
import com.cafepos.service.AuthService;

import java.util.List;
import java.util.Objects;

/**
 * Mengisi data awal demo (akun kasir/manager, menu kopi, makanan ringan)
 * hanya ketika repository masih kosong.
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class DataSeeder {

    private final UserRepository userRepository;
    private final MenuRepository menuRepository;

    public DataSeeder(UserRepository userRepository, MenuRepository menuRepository) {
        this.userRepository = Objects.requireNonNull(userRepository, "userRepository tidak boleh null.");
        this.menuRepository = Objects.requireNonNull(menuRepository, "menuRepository tidak boleh null.");
    }

    public void seedIfEmpty() {
        seedUsersIfEmpty();
        seedMenuIfEmpty();
    }

    private void seedUsersIfEmpty() {
        if (!userRepository.findAll().isEmpty()) {
            return;
        }
        List<User> defaultUsers = List.of(
                new Cashier("USR-001", "Kasir Demo", "kasir", AuthService.hashPassword("kasir123")),
                new Manager("USR-002", "Manager Demo", "manager", AuthService.hashPassword("manager123"))
        );
        try {
            for (User user : defaultUsers) {
                userRepository.save(user);
            }
        } catch (UnsupportedOperationException e) {
            System.err.println("[DataSeeder] Seeding akun demo dilewati karena UserRepository.save() belum diimplementasikan: "
                    + e.getMessage());
        }
    }

    private void seedMenuIfEmpty() {
        if (!menuRepository.findAll().isEmpty()) {
            return;
        }
        List<MenuItem> defaultMenu = List.of(
                new DrinkItem("DRK-001", "Americano", 22000L, 30, DrinkSize.REGULAR, Temperature.HOT, "Normal"),
                new DrinkItem("DRK-002", "Caffe Latte", 28000L, 25, DrinkSize.REGULAR, Temperature.HOT, "Normal"),
                new DrinkItem("DRK-003", "Cappuccino", 28000L, 25, DrinkSize.REGULAR, Temperature.HOT, "Normal"),
                new DrinkItem("DRK-004", "Es Kopi Susu Gula Aren", 25000L, 40, DrinkSize.REGULAR, Temperature.ICED, "Normal"),
                new DrinkItem("DRK-005", "Matcha Latte", 30000L, 20, DrinkSize.REGULAR, Temperature.ICED, "Less Sugar"),
                new FoodItem("FOD-001", "Butter Croissant", 24000L, 15, true, "Hangatkan sebelum disajikan"),
                new FoodItem("FOD-002", "Chocolate Muffin", 22000L, 18, false, "Sajikan suhu ruang"),
                new FoodItem("FOD-003", "Club Sandwich", 35000L, 12, true, "Potong diagonal")
        );
        try {
            for (MenuItem item : defaultMenu) {
                menuRepository.save(item);
            }
        } catch (UnsupportedOperationException e) {
            System.err.println("[DataSeeder] Seeding katalog awal dilewati karena MenuRepository.save() belum diimplementasikan: "
                    + e.getMessage());
        }
    }

    protected UserRepository getUserRepository() {
        return userRepository;
    }

    protected MenuRepository getMenuRepository() {
        return menuRepository;
    }
}
