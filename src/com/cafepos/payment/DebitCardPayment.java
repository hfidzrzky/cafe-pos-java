package com.cafepos.payment;

import com.cafepos.exception.PaymentFailedException;

/**
 * Pembayaran kartu debit (AUD-04: 4 digit terakhir kartu lewat constructor).
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class DebitCardPayment implements PaymentMethod {

    private final String lastFourDigits;

    public DebitCardPayment(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public PaymentResult processPayment(long amountDue) throws PaymentFailedException {
        // TODO - Anggota 4: validasi 4 digit angka kartu dan kembalikan PaymentResult
        throw new UnsupportedOperationException("TODO - Anggota 4: implement DebitCardPayment.processPayment()");
    }

    @Override
    public String getMethodName() {
        return "DEBIT CARD";
    }

    public String getLastFourDigits() {
        return lastFourDigits;
    }
}
