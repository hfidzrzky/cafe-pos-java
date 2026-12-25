package com.cafepos.model.menu;

/**
 * Value object tambahan/topping untuk minuman (DrinkItem).
 * Ownership: Anggota 2 (Domain Menu & Katalog).
 */
public class AddOn {

    private final String id;
    private final String name;
    private final long extraPrice;

    public AddOn(String id, String name, long extraPrice) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID add-on tidak boleh kosong.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama add-on tidak boleh kosong.");
        }
        if (extraPrice < 0L) {
            throw new IllegalArgumentException("Harga add-on tidak boleh negatif.");
        }
        this.id = id;
        this.name = name;
        this.extraPrice = extraPrice;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getExtraPrice() {
        return extraPrice;
    }

    @Override
    public String toString() {
        return name + " (+Rp " + extraPrice + ")";
    }
}
