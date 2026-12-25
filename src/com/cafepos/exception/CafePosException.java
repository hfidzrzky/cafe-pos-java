package com.cafepos.exception;

/**
 * Base checked exception untuk seluruh error bisnis aplikasi Cafe POS.
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class CafePosException extends Exception {

    private static final long serialVersionUID = 1L;

    public CafePosException(String message) {
        super(message);
    }

    public CafePosException(String message, Throwable cause) {
        super(message, cause);
    }
}
