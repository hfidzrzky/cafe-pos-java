package com.cafepos.service;

import com.cafepos.config.AppConfig;
import com.cafepos.discount.DiscountRule;
import com.cafepos.discount.NoDiscount;
import com.cafepos.exception.InsufficientStockException;
import com.cafepos.exception.PaymentFailedException;
import com.cafepos.model.menu.MenuItem;
import com.cafepos.model.order.Order;
import com.cafepos.model.order.OrderItem;
import com.cafepos.model.order.OrderStatus;
import com.cafepos.model.user.User;
import com.cafepos.payment.PaymentMethod;
import com.cafepos.payment.PaymentResult;
import com.cafepos.repository.MenuRepository;
import com.cafepos.repository.OrderRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Orkestrasi siklus transaksi: keranjang, diskon, pajak, pembayaran, stok, dan
 * simpan order.
 * Ownership: Anggota 3 (Engine Transaksi).
 */
public class OrderService {

    private static final DateTimeFormatter ORDER_ID_TIME = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    private static final AtomicInteger ORDER_SEQUENCE = new AtomicInteger(1);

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
        if (user == null) {
            throw new IllegalArgumentException("User tidak boleh null.");
        }
        String timestamp = LocalDateTime.now().format(ORDER_ID_TIME);
        String seq = String.format("%03d", ORDER_SEQUENCE.getAndIncrement());
        String orderId = "ORD-" + timestamp + "-" + seq;

        this.currentOrder = new Order(orderId, user.getId());
        this.activeDiscount = new NoDiscount();
        return this.currentOrder;
    }

    public void addItemToOrder(MenuItem customizedItem, int qty, String notes)
            throws InsufficientStockException {
        ensureActiveOrder();
        if (customizedItem == null) {
            throw new IllegalArgumentException("MenuItem tidak boleh null.");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("Kuantitas item harus > 0.");
        }

        MenuItem catalogItem = menuRepository.findById(customizedItem.getId()).orElse(null);
        if (catalogItem == null || !catalogItem.isActive()) {
            throw new IllegalArgumentException("Menu tidak ditemukan atau tidak aktif: " + customizedItem.getId());
        }

        int totalRequestedQty = getTotalQuantityInCart(customizedItem.getId()) + qty;
        if (!catalogItem.isAvailable(totalRequestedQty)) {
            throw new InsufficientStockException(
                    "Stok tidak mencukupi untuk " + catalogItem.getName()
                            + " (tersedia: " + catalogItem.getStock()
                            + ", diminta: " + totalRequestedQty + ").");
        }

        currentOrder.addItem(customizedItem, qty, notes);
        calculateCurrentTotal();
    }

    public void removeItem(int index) {
        ensureActiveOrder();
        currentOrder.removeItem(index);
        calculateCurrentTotal();
    }

    public void applyDiscount(DiscountRule discountRule) {
        ensureActiveOrder();
        this.activeDiscount = (discountRule != null) ? discountRule : new NoDiscount();
        calculateCurrentTotal();
    }

    public long calculateCurrentTotal() {
        ensureActiveOrder();
        DiscountRule rule = (activeDiscount != null) ? activeDiscount : new NoDiscount();
        long discountAmount = rule.calculateDiscount(currentOrder);
        currentOrder.setDiscountRuleName(rule.getRuleName());
        return currentOrder.calculateTotal(discountAmount, AppConfig.DEFAULT_TAX_RATE);
    }

    public PaymentResult checkout(PaymentMethod paymentMethod)
            throws InsufficientStockException, PaymentFailedException {
        ensureActiveOrder();
        if (currentOrder.getItems().isEmpty()) {
            throw new IllegalArgumentException("Keranjang belanja masih kosong.");
        }
        if (paymentMethod == null) {
            throw new PaymentFailedException("Metode pembayaran belum dipilih.");
        }

        Map<String, Integer> requiredStock = aggregateRequiredStock();
        for (Map.Entry<String, Integer> entry : requiredStock.entrySet()) {
            MenuItem catalogItem = menuRepository.findById(entry.getKey()).orElse(null);
            if (catalogItem == null || !catalogItem.isActive()) {
                throw new InsufficientStockException("Menu " + entry.getKey() + " tidak tersedia.");
            }
            if (!catalogItem.isAvailable(entry.getValue())) {
                throw new InsufficientStockException(
                        "Stok tidak mencukupi untuk " + catalogItem.getName()
                                + " (tersedia: " + catalogItem.getStock()
                                + ", dibutuhkan: " + entry.getValue() + ").");
            }
        }

        long totalAmount = calculateCurrentTotal();
        PaymentResult result = paymentMethod.processPayment(totalAmount);

        // Pemotongan stok & perubahan status hanya dilakukan setelah pembayaran
        // berhasil
        for (Map.Entry<String, Integer> entry : requiredStock.entrySet()) {
            MenuItem catalogItem = menuRepository.findById(entry.getKey()).orElse(null);
            catalogItem.reduceStock(entry.getValue());
            menuRepository.update(catalogItem);
        }

        currentOrder.setPaymentDetails(
                result.getMethodName(),
                result.getAmountPaid(),
                result.getChangeAmount(),
                result.getReferenceCode());
        currentOrder.setStatus(OrderStatus.PAID);
        currentOrder.setStatus(OrderStatus.COMPLETED);
        orderRepository.save(currentOrder);

        return result;
    }

    private int getTotalQuantityInCart(String menuId) {
        int total = 0;
        for (OrderItem item : currentOrder.getItems()) {
            if (item.getMenuItem().getId().equals(menuId)) {
                total += item.getQuantity();
            }
        }
        return total;
    }

    private Map<String, Integer> aggregateRequiredStock() {
        Map<String, Integer> totals = new HashMap<>();
        for (OrderItem item : currentOrder.getItems()) {
            totals.merge(item.getMenuItem().getId(), item.getQuantity(), Integer::sum);
        }
        return totals;
    }

    private void ensureActiveOrder() {
        if (currentOrder == null) {
            throw new IllegalStateException("Belum ada pesanan aktif. Panggil startNewOrder() terlebih dahulu.");
        }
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