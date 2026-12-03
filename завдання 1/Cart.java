import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Cart {
    private List<Product> products; // Список товарів у кошику

    public Cart() {
        this.products = new ArrayList<>();
    }

    // Додавання товару
    public void addProduct(Product product) {
        products.add(product);
    }

    // Видалення конкретного товару (за об'єктом)
    public void removeProduct(Product product) {
        products.remove(product);
    }

    // САМОСТІЙНА РОБОТА №1: видалення товару з кошика за ID.
    // Видаляє одну одиницю товару; повертає true, якщо товар знайдено.
    public boolean removeProductById(int id) {
        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Копія списку, щоб запобігти змінам ззовні
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public void clear() {
        products.clear();
    }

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
