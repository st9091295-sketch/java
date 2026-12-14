package dut.pd3.practics.practic1.shop;

import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * Кошик: зберігає товари, які користувач додає.
 * Lombok @NoArgsConstructor створює порожній конструктор,
 * список ініціалізується одразу в полі.
 * Геттер getProducts() написаний вручну, бо повертає копію списку
 * (щоб кошик не можна було змінити ззовні).
 */
@NoArgsConstructor
public class Cart {
    private final List<Product> products = new ArrayList<>(); // Список товарів у кошику

    // Додавання товару до кошика
    public void addProduct(Product product) {
        products.add(product);
    }

    // Видалення товару з кошика
    public void removeProduct(Product product) {
        products.remove(product);
    }

    // Самостійна робота: видалення товару з кошика за ID
    public boolean removeProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                products.remove(product); // видаляємо один екземпляр
                return true;
            }
        }
        return false;
    }

    // Повертаємо копію списку, щоб запобігти змінам ззовні
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    // Очищення кошика після оформлення замовлення
    public void clear() {
        products.clear();
    }

    // Загальна вартість товарів у кошику
    public double getTotalPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        if (products.isEmpty()) {
            return "Кошик порожній.";
        }
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product product : products) {
            sb.append(product).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", getTotalPrice()));
        return sb.toString();
    }
}
