import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int counter = 0;        // лічильник для унікальних номерів замовлень

    private final int id;                  // Номер замовлення
    private final LocalDateTime createdAt; // Дата й час створення
    private List<Product> products;        // Товари в замовленні
    private double totalPrice;             // Загальна вартість
    private String status;                 // Статус замовлення

    public Order(Cart cart) {
        this.id = ++counter;
        this.createdAt = LocalDateTime.now();
        this.products = new ArrayList<>(cart.getProducts()); // Копія товарів з кошика
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    public void setStatus(String status) { this.status = status; }
    public int getId() { return id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Product> getProducts() { return products; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Замовлення №").append(id).append(" від ")
          .append(createdAt.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))).append(":\n");
        for (Product product : products) {
            sb.append(product).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", totalPrice)).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
