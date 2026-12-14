import java.util.ArrayList;
import java.util.List;

/**
 * Клас Cart зберігає товари, які користувач додає до кошика.
 */
public class Cart {
    private List<Product> products; // Список товарів у кошику

    // Конструктор класу
    public Cart() {
        this.products = new ArrayList<>();
    }

    // Метод для додавання товару до кошика
    public void addProduct(Product product) {
        products.add(product);
    }

    // Метод для видалення товару з кошика
    public void removeProduct(Product product) {
        products.remove(product);
    }

    // Самостійна робота: видалення товару з кошика за ID
    // Повертає true, якщо товар знайдено і видалено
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

    // Перевірка, чи кошик порожній
    public boolean isEmpty() {
        return products.isEmpty();
    }

    // Очищення списку товарів у кошику
    public void clear() {
        products.clear();
    }

    // Метод для отримання загальної вартості товарів у кошику
    public double getTotalPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    // Метод для виведення інформації про всі товари у кошику
    @Override
    public String toString() {
        if (products.isEmpty()) {
            return "Кошик порожній.";
        }
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }
        sb.append("Загальна вартість: ").append(String.format("%.2f", getTotalPrice()));
        return sb.toString();
    }
}
