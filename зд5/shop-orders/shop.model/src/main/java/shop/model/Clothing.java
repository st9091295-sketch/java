package shop.model;

import lombok.Builder;

/** Одяг. Об'єкти створюються через Lombok-білдер: Clothing.builder()...build(). */
public final class Clothing extends Product {
    private final String size;
    private final String color;
    private final String material;

    @Builder
    public Clothing(long id, String name, double price, String size, String color, String material) {
        super(id, name, price);
        this.size = size;
        this.color = color;
        this.material = material;
    }

    public String getSize() { return size; }
    public String getColor() { return color; }
    public String getMaterial() { return material; }

    @Override
    public String category() { return "CLOTHING"; }

    @Override
    public String toString() {
        return String.format("Clothing{id=%d, '%s', size=%s, color=%s, material=%s, price=%.2f}",
                getId(), getName(), size, color, material, getPrice());
    }
}
