package shop.model;

/** Базовий тип товару. Уся система працює лише з Product та його підтипами. */
public abstract class Product {
    private final long id;
    private final String name;
    private final double price;

    protected Product(long id, String name, double price) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Назва товару не може бути порожньою");
        if (price < 0) throw new IllegalArgumentException("Ціна не може бути від'ємною");
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    /** Назва категорії (ELECTRONICS, CLOTHING, ...). */
    public abstract String category();
}
