package com.cafepos.exception;

/**
 * Dilempar ketika pengguna tanpa hak akses mencoba menjalankan fitur terproteksi.
 * Ownership: Anggota 1 (Tech Lead & Integrator).
 */
public class UnauthorizedAccessException extends CafePosException {

    private static final long serialVersionUID = 1L;

    public UnauthorizedAccessException(String message) {
        super(message);
    }
}
