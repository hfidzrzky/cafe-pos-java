package com.cafepos.service;

import com.cafepos.exception.UnauthorizedAccessException;
import com.cafepos.repository.OrderRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Agregasi laporan omzet harian, jumlah transaksi, dan menu terlaris (Manager).
 * Ownership: Anggota 5 (Auth, Storage & Laporan).
 */
public class ReportService {

    private final OrderRepository orderRepository;
    private final AuthService authService;

    public ReportService(OrderRepository orderRepository, AuthService authService) {
        this.orderRepository = orderRepository;
        this.authService = authService;
    }

    public long getDailyRevenue(LocalDate date) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 5: jumlahkan totalAmount dari transaksi PAID/COMPLETED pada tanggal tersebut
        throw new UnsupportedOperationException("TODO - Anggota 5: implement ReportService.getDailyRevenue()");
    }

    public int getTotalTransactions(LocalDate date) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 5: hitung jumlah transaksi selesai pada tanggal tersebut
        throw new UnsupportedOperationException("TODO - Anggota 5: implement ReportService.getTotalTransactions()");
    }

    public List<Map.Entry<String, Integer>> getTopSellingItems(int limit) throws UnauthorizedAccessException {
        authService.requireManagerRole();
        // TODO - Anggota 5: agregasi quantity berdasarkan itemNameSnapshot dan urutkan descending
        throw new UnsupportedOperationException("TODO - Anggota 5: implement ReportService.getTopSellingItems()");
    }

    protected OrderRepository getOrderRepository() {
        return orderRepository;
    }
}
