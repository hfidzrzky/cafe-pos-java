package com.cafepos.payment;

import com.cafepos.exception.PaymentFailedException;

/**
 * Pembayaran simulasi QRIS dengan kode referensi unik.
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public class QrisPayment implements PaymentMethod {

    @Override
    public PaymentResult processPayment(long amountDue) throws PaymentFailedException {
        // TODO - Anggota 4: generate referenceCode QRIS dan kembalikan PaymentResult
        throw new UnsupportedOperationException("TODO - Anggota 4: implement QrisPayment.processPayment()");
    }

    @Override
    public String getMethodName() {
        return "QRIS";
    }
}
