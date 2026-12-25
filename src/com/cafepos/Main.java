package com.cafepos;

import com.cafepos.config.AppConfig;
import com.cafepos.repository.FileStorageHelper;
import com.cafepos.repository.InMemoryMenuRepository;
import com.cafepos.repository.InMemoryOrderRepository;
import com.cafepos.repository.InMemoryUserRepository;
import com.cafepos.seed.DataSeeder;
import com.cafepos.service.AuthService;
import com.cafepos.service.MenuService;
import com.cafepos.service.OrderService;
import com.cafepos.service.ReceiptService;
import com.cafepos.service.ReportService;
import com.cafepos.ui.CashierView;
import com.cafepos.ui.InputHelper;
import com.cafepos.ui.LoginView;
import com.cafepos.ui.ManagerView;

import java.nio.file.Path;
import java.util.Scanner;

/**
 * Entry point aplikasi Cafe POS OOP.
 * Bertanggung jawab atas wiring dependency (Constructor Injection - DIP) dan meluncurkan LoginView.
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class Main {

    public static void main(String[] args) {
        // 1. Storage & Repository layer
        FileStorageHelper storageHelper = new FileStorageHelper();
        InMemoryUserRepository userRepository = new InMemoryUserRepository(
                Path.of(AppConfig.USERS_CSV), storageHelper);
        InMemoryMenuRepository menuRepository = new InMemoryMenuRepository(
                Path.of(AppConfig.MENU_CSV), storageHelper);
        InMemoryOrderRepository orderRepository = new InMemoryOrderRepository(
                Path.of(AppConfig.ORDERS_CSV), Path.of(AppConfig.ORDER_ITEMS_CSV), storageHelper);

        // 2. Muat data CSV (saat repository sudah diimplementasikan oleh Anggota 5)
        userRepository.loadFromCsv();
        menuRepository.loadFromCsv();
        orderRepository.loadFromCsv();

        // 3. Seed data awal bila kosong (Anggota 1)
        DataSeeder seeder = new DataSeeder(userRepository, menuRepository);
        seeder.seedIfEmpty();

        // 4. Service layer (Constructor Injection)
        AuthService authService = new AuthService(userRepository);
        MenuService menuService = new MenuService(menuRepository, authService);
        ReceiptService receiptService = new ReceiptService(Path.of(AppConfig.RECEIPTS_DIR));
        OrderService orderService = new OrderService(menuRepository, orderRepository, receiptService);
        ReportService reportService = new ReportService(orderRepository, authService);

        // 5. UI layer
        try (Scanner scanner = new Scanner(System.in)) {
            InputHelper inputHelper = new InputHelper(scanner);
            CashierView cashierView = new CashierView(menuService, orderService, receiptService, inputHelper);
            ManagerView managerView = new ManagerView(menuService, reportService, inputHelper);
            LoginView loginView = new LoginView(authService, cashierView, managerView, inputHelper);
            loginView.show();
        }
    }
}
