package com.cafepos.config;

/**
 * Konfigurasi terpusat aplikasi Cafe POS OOP (SSOT).
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public final class AppConfig {

    public static final String APP_NAME = "Cafe POS OOP";
    public static final String APP_VERSION = "1.0.0-scaffold";

    // Path penyimpanan data lokal (CSV) dan hasil ekspor struk
    public static final String DATA_DIR = "data";
    public static final String USERS_CSV = DATA_DIR + "/users.csv";
    public static final String MENU_CSV = DATA_DIR + "/menu.csv";
    public static final String ORDERS_CSV = DATA_DIR + "/orders.csv";
    public static final String ORDER_ITEMS_CSV = DATA_DIR + "/order_items.csv";
    public static final String RECEIPTS_DIR = "receipts";

    // Aturan finansial terpusat
    public static final double DEFAULT_TAX_RATE = 0.10; // PPN 10%
    public static final String CURRENCY_PREFIX = "Rp ";

    private AppConfig() {
        // Utility class
    }
}
