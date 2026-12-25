package com.cafepos.test;

import com.cafepos.model.enums.DrinkSize;
import com.cafepos.model.enums.Temperature;
import com.cafepos.model.menu.DrinkItem;
import com.cafepos.model.menu.FoodItem;
import com.cafepos.model.order.Order;
import com.cafepos.model.order.OrderItem;

public class OrderTest {
    public static void main(String[] args) {
        // 1. Setup menu contoh menggunakan anonymous subclass sementara
        // agar bisa dites sebelum implementasi Anggota 2 selesai
        DrinkItem latte = createDummyDrink("M01", "Caffe Latte", 25000L, 10,
                DrinkSize.REGULAR, Temperature.HOT, "Normal");
        FoodItem croissant = createDummyFood("M02", "Croissant", 20000L, 5,
                true, "Potong dua");

        Order order = new Order("ORD-TEST-001", "U01");

        // 2. Test Overloading addItem + Defensive Copy + penggabungan item (AUD-05,
        // AUD-08)
        order.addItem(latte); // qty 1, HOT REGULAR
        order.addItem(latte, 2); // item identik -> digabung jadi qty 3
        order.addItem(croissant, 1, "Hangat"); // item berbeda -> baris baru

        assertEq("Jumlah baris item harus 2", 2, order.getItems().size());
        assertEq("Qty Latte harus tergabung jadi 3", 3, order.getItems().get(0).getQuantity());
        assertEq("Subtotal awal (3*25000 + 20000)", 95000L, order.getSubtotal());

        // 3. Test TC-08: Ubah harga katalog setelah masuk keranjang (snapshot harus
        // aman)
        latte.setBasePrice(30000L);
        assertEq("Harga snapshot Latte tetap 25000", 25000L,
                order.getItems().get(0).getUnitPriceSnapshot());
        assertEq("Subtotal tetap 95000", 95000L, order.getSubtotal());

        // 4. Test TC-07: Diskon normal & pajak 10% (AUD-06)
        long totalNormal = order.calculateTotal(15000L, 0.10);
        // taxableBase = 95000 - 15000 = 80000, tax = 8000, total = 88000
        assertEq("Total diskon normal", 88000L, totalNormal);
        assertEq("Pajak normal", 8000L, order.getTaxAmount());

        // 5. Test TC-07: Voucher > subtotal -> total minimal Rp 0 & pajak 0
        long totalZero = order.calculateTotal(500000L, 0.10);
        assertEq("Total saat diskon > subtotal harus 0", 0L, totalZero);
        assertEq("Pajak saat base 0 harus 0", 0L, order.getTaxAmount());

        // 6. Test removeItem
        order.removeItem(1); // hapus Croissant
        assertEq("Sisa 1 baris item", 1, order.getItems().size());
        assertEq("Subtotal sisa Latte (3*25000)", 75000L, order.getSubtotal());

        // 7. Test TC-05: Validasi qty <= 0
        try {
            order.addItem(croissant, 0);
            throw new AssertionError("GAGAL: qty <= 0 seharusnya melempar IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("OK - qty <= 0 ditolak: " + e.getMessage());
        }

        // 8. Test kustomisasi berbeda tidak digabung (AUD-08)
        DrinkItem latteLarge = (DrinkItem) latte.copy();
        latteLarge.setSize(DrinkSize.LARGE);
        latteLarge.setTemperature(Temperature.ICED);
        order.addItem(latteLarge, 1, "Less Ice");
        assertEq("Kustomisasi berbeda jadi baris baru", 2, order.getItems().size());

        System.out.println("\nSEMUA TEST ORDER LULUS!");
        for (OrderItem item : order.getItems()) {
            System.out.println(" - " + item.getItemNameSnapshot()
                    + " [" + item.getCustomizationSummary() + "]"
                    + " x" + item.getQuantity()
                    + " = Rp " + item.getLineTotal());
        }
    }

    private static DrinkItem createDummyDrink(String id, String name, long price, int stock,
            DrinkSize size, Temperature temp, String sugar) {
        return new DrinkItem(id, name, price, stock, size, temp, sugar) {
            @Override
            public long calculateFinalPrice() {
                return getBasePrice() + getSize().getExtraPrice();
            }

            @Override
            public DrinkItem copy() {
                return createDummyDrink(getId(), getName(), getBasePrice(), getStock(),
                        getSize(), getTemperature(), getSugarLevel());
            }
        };
    }

    private static FoodItem createDummyFood(String id, String name, long price, int stock,
            boolean isHeated, String servingNote) {
        return new FoodItem(id, name, price, stock, isHeated, servingNote) {
            @Override
            public long calculateFinalPrice() {
                return getBasePrice();
            }

            @Override
            public FoodItem copy() {
                return createDummyFood(getId(), getName(), getBasePrice(), getStock(),
                        isHeated(), getServingNote());
            }
        };
    }

    private static void assertEq(String label, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError("GAGAL [" + label + "] expected=" + expected + ", actual=" + actual);
        }
        System.out.println("OK - " + label + " (" + actual + ")");
    }
}