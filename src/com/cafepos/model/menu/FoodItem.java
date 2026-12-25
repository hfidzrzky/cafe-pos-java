package com.cafepos.model.menu;

/**
 * Representasi item makanan ringan (tanpa addOns sesuai hasil audit AUD-07).
 * Ownership: Anggota 2 (Domain Menu & Katalog).
 */
public class FoodItem extends MenuItem {

    private boolean heated;
    private String servingNote;

    public FoodItem(String id, String name, long basePrice, int stock,
                    boolean heated, String servingNote) {
        super(id, name, basePrice, stock);
        this.heated = heated;
        this.servingNote = (servingNote != null) ? servingNote : "";
    }

    @Override
    public long calculateFinalPrice() {
        // TODO - Anggota 2: kembalikan basePrice (atau aturan khusus jika diperlukan)
        throw new UnsupportedOperationException("TODO - Anggota 2: implement FoodItem.calculateFinalPrice()");
    }

    @Override
    public MenuItem copy() {
        FoodItem cloned = new FoodItem(getId(), getName(), getBasePrice(), getStock(),
                heated, servingNote);
        cloned.setActive(isActive());
        return cloned;
    }

    public boolean isHeated() {
        return heated;
    }

    public void setHeated(boolean heated) {
        this.heated = heated;
    }

    public String getServingNote() {
        return servingNote;
    }

    public void setServingNote(String servingNote) {
        this.servingNote = (servingNote != null) ? servingNote : "";
    }
}
