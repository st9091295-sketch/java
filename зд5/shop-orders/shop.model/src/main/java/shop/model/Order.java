package shop.model;

/**
 * Замовлення на товар типу T. Обмеження {@code T extends Product} гарантує,
 * що Order<String> або Order<Integer> не скомпілюються.
 */
public class Order<T extends Product> {
    private final long id;
    private final String customer;
    private final T product;
    private final int quantity;
    private volatile OrderStatus status = OrderStatus.NEW;   // volatile: читається з інших потоків
    private volatile double finalPrice;

    public Order(long id, String customer, T product, int quantity) {
        if (product == null) throw new IllegalArgumentException("Товар обов'язковий");
        if (quantity <= 0) throw new IllegalArgumentException("Кількість має бути додатною");
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.finalPrice = product.getPrice() * quantity;
    }

    public long getId() { return id; }
    public String getCustomer() { return customer; }
    public T getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public double getFinalPrice() { return finalPrice; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }

    /** Сума без знижок. */
    public double getTotal() { return product.getPrice() * quantity; }

    @Override
    public String toString() {
        return String.format("Order#%d[%s x%d, клієнт=%s, сума=%.2f, статус=%s]",
                id, product.getName(), quantity, customer, finalPrice, status);
    }
}
