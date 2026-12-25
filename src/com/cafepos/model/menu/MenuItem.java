package com.cafepos.model.menu;

import com.cafepos.exception.InsufficientStockException;

/**
 * Abstract base class untuk seluruh item katalog menu.
 * Ownership: Anggota 2 (Domain Menu & Katalog).
 */
public abstract class MenuItem {

    private String id;
    private String name;
    private long basePrice;
    private int stock;
    private boolean active;

    protected MenuItem(String id, String name, long basePrice, int stock) {
        this(id, name, basePrice, stock, true);
    }

    protected MenuItem(String id, String name, long basePrice, int stock, boolean active) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID menu tidak boleh kosong.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama menu tidak boleh kosong.");
        }
        if (basePrice < 0L) {
            throw new IllegalArgumentException("Harga menu tidak boleh negatif.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stok menu tidak boleh negatif.");
        }
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stock = stock;
        this.active = active;
    }

    public abstract long calculateFinalPrice();

    /**
     * Membuat salinan aman (defensive copy) agar kustomisasi di keranjang
     * tidak memutasi objek katalog asli di repository.
     */
    public abstract MenuItem copy();

    public boolean isAvailable(int qty) {
        return active && qty > 0 && stock >= qty;
    }

    public void reduceStock(int qty) throws InsufficientStockException {
        if (qty <= 0) {
            throw new IllegalArgumentException("Jumlah pengurangan stok harus > 0.");
        }
        if (stock < qty) {
            throw new InsufficientStockException(
                    "Stok tidak cukup untuk " + name + " (tersedia: " + stock + ", diminta: " + qty + ").");
        }
        this.stock -= qty;
    }

    public void restock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Jumlah restock harus > 0.");
        }
        this.stock += qty;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID menu tidak boleh kosong.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama menu tidak boleh kosong.");
        }
        this.name = name;
    }

    public long getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(long basePrice) {
        if (basePrice < 0L) {
            throw new IllegalArgumentException("Harga menu tidak boleh negatif.");
        }
        this.basePrice = basePrice;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stok menu tidak boleh negatif.");
        }
        this.stock = stock;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Rp %d (stok: %d)", id, name, basePrice, stock);
    }
}
