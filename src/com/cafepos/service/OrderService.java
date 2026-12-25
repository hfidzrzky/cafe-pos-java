package com.cafepos.service;

import com.cafepos.discount.DiscountRule;
import com.cafepos.discount.NoDiscount;
import com.cafepos.exception.InsufficientStockException;
import com.cafepos.exception.PaymentFailedException;
import com.cafepos.model.menu.MenuItem;
import com.cafepos.model.order.Order;
import com.cafepos.model.user.User;
import com.cafepos.payment.PaymentMethod;
import com.cafepos.payment.PaymentResult;
import com.cafepos.repository.MenuRepository;
import com.cafepos.repository.OrderRepository;

/**
 * Orkestrasi siklus transaksi: keranjang, diskon, pajak, pembayaran, stok, dan simpan order.
 * Ownership: Anggota 3 (Engine Transaksi).
 */
public class OrderService {

    private final MenuRepository menuRepository;
    private final OrderRepository orderRepository;
    private final ReceiptService receiptService;

    private Order currentOrder;
    private DiscountRule activeDiscount = new NoDiscount();

    public OrderService(MenuRepository menuRepository, OrderRepository orderRepository,
                        ReceiptService receiptService) {
        this.menuRepository = menuRepository;
        this.orderRepository = orderRepository;
        this.receiptService = receiptService;
    }

    public Order startNewOrder(User user) {
        // TODO - Anggota 3: generate orderId unik, inisialisasi Order berstatus DRAFT & reset activeDiscount
        throw new UnsupportedOperationException("TODO - Anggota 3: implement OrderService.startNewOrder()");
    }

    public void addItemToOrder(MenuItem customizedItem, int qty, String notes)
            throws InsufficientStockException {
        // TODO - Anggota 3: cek stok item katalog di menuRepository, lalu tambahkan ke currentOrder
        throw new UnsupportedOperationException("TODO - Anggota 3: implement OrderService.addItemToOrder()");
    }

    public void removeItem(int index) {
        // TODO - Anggota 3: hapus item berdasarkan index pada currentOrder
        throw new UnsupportedOperationException("TODO - Anggota 3: implement OrderService.removeItem()");
    }

    public void applyDiscount(DiscountRule discountRule) {
        // TODO - Anggota 3: simpan activeDiscount (fallback NoDiscount jika null) dan hitung ulang total
        throw new UnsupportedOperationException("TODO - Anggota 3: implement OrderService.applyDiscount()");
    }

    public long calculateCurrentTotal() {
        // TODO - Anggota 3: hitung diskon via activeDiscount.calculateDiscount(currentOrder)
        // lalu panggil currentOrder.calculateTotal(discountAmount, AppConfig.DEFAULT_TAX_RATE)
        throw new UnsupportedOperationException("TODO - Anggota 3: implement OrderService.calculateCurrentTotal()");
    }

    public PaymentResult checkout(PaymentMethod paymentMethod)
            throws InsufficientStockException, PaymentFailedException {
        // TODO - Anggota 3:
        // 1. Verifikasi seluruh stok item mencukupi sebelum pembayaran
        // 2. Hitung total akhir dan panggil paymentMethod.processPayment(total)
        // 3. Jika sukses: kurangi stok di menuRepository, set status PAID -> COMPLETED, simpan ke orderRepository
        throw new UnsupportedOperationException("TODO - Anggota 3: implement OrderService.checkout()");
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public DiscountRule getActiveDiscount() {
        return activeDiscount;
    }

    protected MenuRepository getMenuRepository() {
        return menuRepository;
    }

    protected OrderRepository getOrderRepository() {
        return orderRepository;
    }

    protected ReceiptService getReceiptService() {
        return receiptService;
    }
}
