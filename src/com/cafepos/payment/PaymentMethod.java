package com.cafepos.payment;

import com.cafepos.exception.PaymentFailedException;

/**
 * Kontrak Strategy Pattern untuk metode pembayaran.
 * Ownership: Anggota 4 (Payment, Promo & Struk).
 */
public interface PaymentMethod {

    PaymentResult processPayment(long amountDue) throws PaymentFailedException;

    String getMethodName();
}
