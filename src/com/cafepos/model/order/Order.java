package com.cafepos.model.order;

import com.cafepos.model.menu.MenuItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entitas transaksi utama (Composition: memiliki List<OrderItem>).
 * Bebas cyclic dependency ke package discount (AUD-01):
 * calculateTotal menerima nominal diskon bertipe long, bukan DiscountRule.
 * Ownership: Anggota 3 (Engine Transaksi).
 */
public class Order {

    private final String orderId;
    private final LocalDateTime createdAt;
    private final String cashierId;
    private OrderStatus status;
    private final List<OrderItem> items = new ArrayList<>();

    private long subtotal;
    private String discountRuleName;
    private long discountAmount;
    private double taxRate;
    private long taxAmount;
    private long totalAmount;
    private String paymentMethodName;
    private long amountPaid;
    private long changeAmount;
    private String paymentReference;

    public Order(String orderId, String cashierId) {
        this(orderId, LocalDateTime.now(), cashierId, OrderStatus.DRAFT);
    }

    public Order(String orderId, LocalDateTime createdAt, String cashierId, OrderStatus status) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID tidak boleh kosong.");
        }
        if (cashierId == null || cashierId.isBlank()) {
            throw new IllegalArgumentException("Cashier ID tidak boleh kosong.");
        }
        this.orderId = orderId;
        this.createdAt = (createdAt != null) ? createdAt : LocalDateTime.now();
        this.cashierId = cashierId;
        this.status = (status != null) ? status : OrderStatus.DRAFT;
        this.discountRuleName = "No Discount";
        this.paymentMethodName = "";
        this.paymentReference = "";
    }

    // === Overloaded addItem() (Polymorphism - Compile Time) ===

    public void addItem(MenuItem item) {
        addItem(item, 1, "");
    }

    public void addItem(MenuItem item, int qty) {
        addItem(item, qty, "");
    }

    public void addItem(MenuItem item, int qty, String notes) {
        // TODO - Anggota 3: buat defensive copy, snapshot harga via calculateFinalPrice(),
        // dan hanya gabungkan item jika menuId + kustomisasi + notes identik (AUD-05, AUD-08)
        throw new UnsupportedOperationException("TODO - Anggota 3: implement Order.addItem(MenuItem, int, String)");
    }

    public void removeItem(int index) {
        // TODO - Anggota 3: validasi index dan hapus baris item dari keranjang
        throw new UnsupportedOperationException("TODO - Anggota 3: implement Order.removeItem(int)");
    }

    public long getSubtotal() {
        // TODO - Anggota 3: jumlahkan OrderItem.getLineTotal() dan simpan ke field subtotal
        throw new UnsupportedOperationException("TODO - Anggota 3: implement Order.getSubtotal()");
    }

    /**
     * Menghitung total akhir berdasarkan rumus AUD-06:
     * taxableBase = max(0, subtotal - clamp(discountAmount, 0, subtotal))
     * taxAmount   = round(taxableBase * taxRate)
     * totalAmount = taxableBase + taxAmount
     */
    public long calculateTotal(long discountAmount, double taxRate) {
        // TODO - Anggota 3: terapkan rumus AUD-06 dan update field subtotal/discount/tax/total
        throw new UnsupportedOperationException("TODO - Anggota 3: implement Order.calculateTotal(long, double)");
    }

    public String getOrderId() {
        return orderId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCashierId() {
        return cashierId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status order tidak boleh null.");
        }
        this.status = status;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public String getDiscountRuleName() {
        return discountRuleName;
    }

    public void setDiscountRuleName(String discountRuleName) {
        this.discountRuleName = (discountRuleName != null) ? discountRuleName : "No Discount";
    }

    public long getDiscountAmount() {
        return discountAmount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public long getTaxAmount() {
        return taxAmount;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public void setPaymentDetails(String paymentMethodName, long amountPaid,
                                  long changeAmount, String paymentReference) {
        this.paymentMethodName = (paymentMethodName != null) ? paymentMethodName : "";
        this.amountPaid = amountPaid;
        this.changeAmount = changeAmount;
        this.paymentReference = (paymentReference != null) ? paymentReference : "";
    }

    public long getAmountPaid() {
        return amountPaid;
    }

    public long getChangeAmount() {
        return changeAmount;
    }

    public String getPaymentReference() {
        return paymentReference;
    }
}
