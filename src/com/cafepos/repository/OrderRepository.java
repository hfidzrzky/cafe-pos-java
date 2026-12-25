package com.cafepos.repository;

import com.cafepos.model.order.Order;
import com.cafepos.model.order.OrderStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Kontrak Repository Pattern untuk akses data transaksi pesanan.
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public interface OrderRepository {

    void save(Order order);

    Optional<Order> findById(String id);

    List<Order> findAll();

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByDate(LocalDate date);
}
