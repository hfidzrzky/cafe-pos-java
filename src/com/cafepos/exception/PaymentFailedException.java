package com.cafepos.exception;

/**
 * Dilempar ketika proses pembayaran gagal (mis. uang tunai kurang).
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class PaymentFailedException extends CafePosException {

    private static final long serialVersionUID = 1L;

    public PaymentFailedException(String message) {
        super(message);
    }
}
