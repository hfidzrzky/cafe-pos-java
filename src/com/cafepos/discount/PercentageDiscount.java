package com.cafepos.discount;

import com.cafepos.model.order.Order;

/**
 * Diskon berbasis persentase (mis. Happy Hour 10%, Member 15%).
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class PercentageDiscount implements DiscountRule {

    private final String name;
    private final double percentage;

    public PercentageDiscount(String name, double percentage) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama promo tidak boleh kosong.");
        }
        if (percentage < 0.0 || percentage > 100.0) {
            throw new IllegalArgumentException("Persentase diskon harus di antara 0 dan 100.");
        }
        this.name = name;
        this.percentage = percentage;
    }

    @Override
    public long calculateDiscount(Order order) {
        // TODO - Anggota 4: Math.round(order.getSubtotal() * (percentage / 100.0))
        throw new UnsupportedOperationException("TODO - Anggota 4: implement PercentageDiscount.calculateDiscount()");
    }

    @Override
    public String getRuleName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }
}
