package com.cafepos.model.order;

/**
 * Status siklus hidup pesanan (Order).
 * Ownership: Anggota 3 (Engine Transaksi).
 */
public enum OrderStatus {
    DRAFT,
    PAID,
    PREPARING,
    COMPLETED,
    CANCELLED
}
