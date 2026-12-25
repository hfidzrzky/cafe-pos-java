package com.cafepos.exception;

/**
 * Dilempar ketika kuantitas yang diminta melebihi stok menu tersedia.
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class InsufficientStockException extends CafePosException {

    private static final long serialVersionUID = 1L;

    public InsufficientStockException(String message) {
        super(message);
    }
}
