package dut.pd3.practics.practic1.shop;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Замовлення, зібране з товарів у кошику, та його статус.
 * Lombok @Getter генерує геттери для всіх полів (getId(), getProducts(),
 * getTotalPrice(), getStatus(), getCreatedAt()),
 * @Setter на полі status — лише setStatus(), бо інші поля змінювати не можна.
 */
@Getter
public class Order {
    private static int nextId = 1; // Лічильник для нумерації замовлень (статичне — Lombok не чіпає)

    private final int id;                  // Номер замовлення
    private final List<Product> products;  // Товари в замовленні
    private final double totalPrice;       // Загальна вартість
    @Setter
    private String status;                 // Статус: "Нове", "Оплачене", "Відправлене"
    private final LocalDateTime createdAt; // Дата і час створення

    public Order(Cart cart) {
        this.id = nextId++;
        this.products = new ArrayList<>(cart.getProducts()); // копіюємо товари з кошика
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
        this.createdAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        StringBuilder sb = new StringBuilder("Замовлення №" + id + " від " + createdAt.format(fmt) + ":\n");
        for (Product product : products) {
            sb.append(product).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", totalPrice)).append("\n");
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
