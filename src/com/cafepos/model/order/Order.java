package com.cafepos.model.order;

import com.cafepos.model.menu.DrinkItem;
import com.cafepos.model.menu.FoodItem;
import com.cafepos.model.menu.MenuItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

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
        if (item == null) {
            throw new IllegalArgumentException("MenuItem tidak boleh null.");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("Kuantitas item harus > 0.");
        }

        // Defensive copy agar objek katalog asli tidak termutasi oleh transaksi
        // (AUD-05)
        MenuItem copiedItem = copyMenuItem(item);
        long unitPriceSnapshot = copiedItem.calculateFinalPrice();
        String customizationSummary = buildCustomizationSummary(copiedItem);
        String normalizedNotes = (notes != null) ? notes.trim() : "";

        // Gabungkan kuantitas hanya jika menuId, kustomisasi, dan notes identik
        // (AUD-08)
        for (OrderItem existing : items) {
            boolean sameMenu = Objects.equals(existing.getMenuItem().getId(), copiedItem.getId());
            boolean sameCustom = Objects.equals(existing.getCustomizationSummary(), customizationSummary);
            boolean sameNotes = Objects.equals(existing.getNotes(), normalizedNotes);
            if (sameMenu && sameCustom && sameNotes) {
                existing.setQuantity(existing.getQuantity() + qty);
                getSubtotal();
                return;
            }
        }

        items.add(new OrderItem(copiedItem, qty, normalizedNotes, customizationSummary, unitPriceSnapshot));
        getSubtotal();
    }

    public void removeItem(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("Index item tidak valid: " + index);
        }
        items.remove(index);
        getSubtotal();
    }

    public long getSubtotal() {
        long sum = 0L;
        for (OrderItem item : items) {
            sum += item.getLineTotal();
        }
        this.subtotal = sum;
        return this.subtotal;
    }

    /**
     * Menghitung total akhir berdasarkan rumus AUD-06:
     * taxableBase = max(0, subtotal - clamp(discountAmount, 0, subtotal))
     * taxAmount = round(taxableBase * taxRate)
     * totalAmount = taxableBase + taxAmount
     */
    public long calculateTotal(long discountAmount, double taxRate) {
        if (taxRate < 0.0) {
            throw new IllegalArgumentException("Tarif pajak tidak boleh negatif.");
        }
        long currentSubtotal = getSubtotal();
        long clampedDiscount = Math.min(Math.max(0L, discountAmount), currentSubtotal);
        long taxableBase = Math.max(0L, currentSubtotal - clampedDiscount);

        this.discountAmount = clampedDiscount;
        this.taxRate = taxRate;
        this.taxAmount = Math.round(taxableBase * taxRate);
        this.totalAmount = taxableBase + this.taxAmount;
        return this.totalAmount;
    }

    private MenuItem copyMenuItem(MenuItem source) {
        if (source instanceof DrinkItem drink) {
            return drink.copy();
        }
        if (source instanceof FoodItem food) {
            return food.copy();
        }
        return source;
    }

    private String buildCustomizationSummary(MenuItem item) {
        if (item instanceof DrinkItem drink) {
            StringBuilder summary = new StringBuilder();
            summary.append(drink.getTemperature())
                    .append(" ")
                    .append(drink.getSize());
            if (drink.getSugarLevel() != null && !drink.getSugarLevel().isBlank()) {
                summary.append(", Sugar: ").append(drink.getSugarLevel().trim());
            }
            if (drink.getAddOns() != null && !drink.getAddOns().isEmpty()) {
                summary.append(", Add-ons: ");
                for (int i = 0; i < drink.getAddOns().size(); i++) {
                    if (i > 0) {
                        summary.append("/");
                    }
                    summary.append(drink.getAddOns().get(i).getName());
                }
            }
            return summary.toString();
        }
        if (item instanceof FoodItem food) {
            StringBuilder summary = new StringBuilder();
            summary.append(food.isHeated() ? "Heated" : "Normal");
            if (food.getServingNote() != null && !food.getServingNote().isBlank()) {
                summary.append(", ").append(food.getServingNote().trim());
            }
            return summary.toString();
        }
        return "";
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