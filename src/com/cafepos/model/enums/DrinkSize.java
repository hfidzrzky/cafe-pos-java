package com.cafepos.model.enums;

/**
 * Pilihan ukuran minuman beserta tambahan harga (surcharge).
 * Ownership: Anggota 2 (Domain Menu & Katalog).
 */
public enum DrinkSize {
    REGULAR(0L),
    LARGE(5000L);

    private final long extraPrice;

    DrinkSize(long extraPrice) {
        this.extraPrice = extraPrice;
    }

    public long getExtraPrice() {
        return extraPrice;
    }
}
