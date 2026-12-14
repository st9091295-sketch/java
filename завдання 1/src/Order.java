import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Клас Order визначає замовлення, зібране з товарів у кошику, та його статус.
 */
public class Order {
    private static int nextId = 1; // Лічильник для автоматичної нумерації замовлень

    private int id;                  // Номер замовлення
    private List<Product> products;  // Список товарів у замовленні
    private double totalPrice;       // Загальна вартість замовлення
    private String status;           // Статус замовлення
    private LocalDateTime createdAt; // Дата і час створення

    // Конструктор
    public Order(Cart cart) {
        this.id = nextId++;
        this.products = new ArrayList<>(cart.getProducts()); // Копіювання товарів з кошика
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове"; // Стандартний статус при створенні замовлення
        this.createdAt = LocalDateTime.now();
    }

    // Метод для зміни статусу замовлення
    public void setStatus(String status) {
        this.status = status;
    }

    // Геттери
    public int getId() {
        return id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Метод для виведення інформації про замовлення
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        StringBuilder sb = new StringBuilder("Замовлення №" + id + " від " + createdAt.format(fmt) + ":\n");
        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", totalPrice)).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
