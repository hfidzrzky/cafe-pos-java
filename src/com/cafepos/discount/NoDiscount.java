package com.cafepos.discount;

import com.cafepos.model.order.Order;

/**
 * Strategi default tanpa potongan harga.
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class NoDiscount implements DiscountRule {

    @Override
    public long calculateDiscount(Order order) {
        return 0L;
    }

    @Override
    public String getRuleName() {
        return "No Discount";
    }
}
