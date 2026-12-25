package com.cafepos.model.order;

import com.cafepos.model.menu.MenuItem;

/**
 * Item baris pada keranjang pesanan dengan snapshot nama & harga satuan
 * agar laporan historis tidak berubah saat harga katalog diperbarui.
 * Ownership: Anggota 3 (Engine Transaksi).
 */
public class OrderItem {

    private final MenuItem menuItem;
    private final String itemNameSnapshot;
    private final long unitPriceSnapshot;
    private final String customizationSummary;
    private int quantity;
    private String notes;

    public OrderItem(MenuItem menuItem, int quantity, String notes,
                     String customizationSummary, long unitPriceSnapshot) {
        if (menuItem == null) {
            throw new IllegalArgumentException("MenuItem tidak boleh null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Kuantitas item harus > 0.");
        }
        if (unitPriceSnapshot < 0L) {
            throw new IllegalArgumentException("Harga snapshot tidak boleh negatif.");
        }
        this.menuItem = menuItem;
        this.itemNameSnapshot = menuItem.getName();
        this.unitPriceSnapshot = unitPriceSnapshot;
        this.customizationSummary = (customizationSummary != null) ? customizationSummary : "";
        this.quantity = quantity;
        this.notes = (notes != null) ? notes : "";
    }

    public long getLineTotal() {
        return unitPriceSnapshot * quantity;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public String getItemNameSnapshot() {
        return itemNameSnapshot;
    }

    public long getUnitPriceSnapshot() {
        return unitPriceSnapshot;
    }

    public String getCustomizationSummary() {
        return customizationSummary;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Kuantitas item harus > 0.");
        }
        this.quantity = quantity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = (notes != null) ? notes : "";
    }
}
