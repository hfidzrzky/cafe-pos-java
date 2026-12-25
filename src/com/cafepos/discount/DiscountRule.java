package com.cafepos.discount;

import com.cafepos.model.order.Order;

/**
 * Kontrak Strategy Pattern untuk aturan promo/diskon.
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public interface DiscountRule {

    long calculateDiscount(Order order);

    String getRuleName();
}
