package com.cafepos.model.menu;

import com.cafepos.model.enums.DrinkSize;
import com.cafepos.model.enums.Temperature;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representasi item minuman dengan kustomisasi ukuran, suhu, gula, dan add-on.
 * Ownership: Anggota 2 (Domain Menu & Katalog).
 */
public class DrinkItem extends MenuItem {

    private DrinkSize size;
    private Temperature temperature;
    private String sugarLevel;
    private final List<AddOn> addOns = new ArrayList<>();

    public DrinkItem(String id, String name, long basePrice, int stock,
                     DrinkSize size, Temperature temperature, String sugarLevel) {
        super(id, name, basePrice, stock);
        this.size = (size != null) ? size : DrinkSize.REGULAR;
        this.temperature = (temperature != null) ? temperature : Temperature.HOT;
        this.sugarLevel = (sugarLevel != null && !sugarLevel.isBlank()) ? sugarLevel : "Normal";
    }

    @Override
    public long calculateFinalPrice() {
        long total = getBasePrice() + size.getExtraPrice();
        for (AddOn addOn : addOns) {
            total += addOn.getExtraPrice();
        }
        return total;
    }

    @Override
    public MenuItem copy() {
        DrinkItem cloned = new DrinkItem(getId(), getName(), getBasePrice(), getStock(),
                size, temperature, sugarLevel);
        cloned.setActive(isActive());
        cloned.addOns.addAll(this.addOns);
        return cloned;
    }

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = (size != null) ? size : DrinkSize.REGULAR;
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public void setTemperature(Temperature temperature) {
        this.temperature = (temperature != null) ? temperature : Temperature.HOT;
    }

    public String getSugarLevel() {
        return sugarLevel;
    }

    public void setSugarLevel(String sugarLevel) {
        this.sugarLevel = (sugarLevel != null && !sugarLevel.isBlank()) ? sugarLevel : "Normal";
    }

    public List<AddOn> getAddOns() {
        return Collections.unmodifiableList(addOns);
    }

    public void addAddOn(AddOn addOn) {
        if (addOn == null) {
            throw new IllegalArgumentException("Add-on tidak boleh null.");
        }
        addOns.add(addOn);
    }

    public void clearAddOns() {
        addOns.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("[%s] %s - Rp %d (%s, %s, Gula: %s, stok: %d)",
                getId(), getName(), calculateFinalPrice(), size, temperature, sugarLevel, getStock()));
        if (!addOns.isEmpty()) {
            sb.append(" + Add-On: ");
            for (int i = 0; i < addOns.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(addOns.get(i).toString());
            }
        }
        return sb.toString();
    }
}
