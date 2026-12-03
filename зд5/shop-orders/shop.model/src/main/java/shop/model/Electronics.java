package shop.model;

import lombok.Builder;

/** Електроніка. Об'єкти створюються через Lombok-білдер: Electronics.builder()...build(). */
public final class Electronics extends Product {
    private final String brand;
    private final int warrantyMonths;

    @Builder
    public Electronics(long id, String name, double price, String brand, int warrantyMonths) {
        super(id, name, price);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    public String getBrand() { return brand; }
    public int getWarrantyMonths() { return warrantyMonths; }

    @Override
    public String category() { return "ELECTRONICS"; }

    @Override
    public String toString() {
        return String.format("Electronics{id=%d, '%s', brand='%s', price=%.2f, warranty=%d міс.}",
                getId(), getName(), brand, getPrice(), warrantyMonths);
    }
}
