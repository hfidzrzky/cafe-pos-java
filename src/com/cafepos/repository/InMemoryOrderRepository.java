package com.cafepos.repository;

import com.cafepos.model.order.Order;
import com.cafepos.model.order.OrderStatus;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Cache in-memory transaksi yang disinkronkan ke data/orders.csv dan data/order_items.csv (AUD-02).
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> storage = new LinkedHashMap<>();
    private final Path ordersCsvPath;
    private final Path orderItemsCsvPath;
    private final FileStorageHelper storageHelper;

    public InMemoryOrderRepository(Path ordersCsvPath, Path orderItemsCsvPath,
                                   FileStorageHelper storageHelper) {
        this.ordersCsvPath = ordersCsvPath;
        this.orderItemsCsvPath = orderItemsCsvPath;
        this.storageHelper = storageHelper;
    }

    public void loadFromCsv() {
        // TODO - Anggota 5: muat header order dari ordersCsvPath dan item dari orderItemsCsvPath
    }

    public void saveToCsv() {
        // TODO - Anggota 5: simpan header order dan seluruh OrderItem ke CSV
    }

    @Override
    public void save(Order order) {
        // TODO - Anggota 5: simpan order ke storage dan panggil saveToCsv()
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryOrderRepository.save()");
    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<Order> findByStatus(OrderStatus status) {
        // TODO - Anggota 5: filter berdasarkan OrderStatus
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryOrderRepository.findByStatus()");
    }

    @Override
    public List<Order> findByDate(LocalDate date) {
        // TODO - Anggota 5: filter berdasarkan LocalDate createdAt
        throw new UnsupportedOperationException("TODO - Anggota 5: implement InMemoryOrderRepository.findByDate()");
    }

    public Path getOrdersCsvPath() {
        return ordersCsvPath;
    }

    public Path getOrderItemsCsvPath() {
        return orderItemsCsvPath;
    }

    protected FileStorageHelper getStorageHelper() {
        return storageHelper;
    }
}
