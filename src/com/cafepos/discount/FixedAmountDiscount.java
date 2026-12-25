package com.cafepos.discount;

import com.cafepos.model.order.Order;

/**
 * Diskon potongan nominal voucher (mis. Rp 10.000).
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class FixedAmountDiscount implements DiscountRule {

    private final String name;
    private final long amount;

    public FixedAmountDiscount(String name, long amount) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama voucher tidak boleh kosong.");
        }
        if (amount < 0L) {
            throw new IllegalArgumentException("Nominal diskon tidak boleh negatif.");
        }
        this.name = name;
        this.amount = amount;
    }

    @Override
    public long calculateDiscount(Order order) {
        // TODO - Anggota 4: kembalikan Math.min(amount, order.getSubtotal())
        throw new UnsupportedOperationException("TODO - Anggota 4: implement FixedAmountDiscount.calculateDiscount()");
    }

    @Override
    public String getRuleName() {
        return name;
    }

    public long getAmount() {
        return amount;
    }
}
