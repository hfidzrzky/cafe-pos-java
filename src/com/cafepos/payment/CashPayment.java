package com.cafepos.payment;

import com.cafepos.exception.PaymentFailedException;

/**
 * Pembayaran tunai (AUD-04: uang tunai diterima lewat constructor).
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class CashPayment implements PaymentMethod {

    private final long cashReceived;

    public CashPayment(long cashReceived) {
        this.cashReceived = cashReceived;
    }

    @Override
    public PaymentResult processPayment(long amountDue) throws PaymentFailedException {
        // TODO - Anggota 4: validasi cashReceived >= amountDue dan hitung kembalian
        throw new UnsupportedOperationException("TODO - Anggota 4: implement CashPayment.processPayment()");
    }

    @Override
    public String getMethodName() {
        return "CASH";
    }

    public long getCashReceived() {
        return cashReceived;
    }
}
