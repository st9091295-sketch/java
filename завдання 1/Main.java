import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    // Безпечне читання цілого числа (не падає на неправильному вводі)
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            if (prompt != null) System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Будь ласка, введіть ціле число.");
            }
        }
    }

    private static Product findById(List<Product> catalog, int id) {
        for (Product p : catalog) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // САМОСТІЙНА РОБОТА №3: пошук за назвою або категорією (без урахування регістру)
    private static List<Product> search(List<Product> catalog, String query, boolean byCategory) {
        List<Product> result = new ArrayList<>();
        String q = query.toLowerCase();
        for (Product p : catalog) {
            String field = byCategory ? p.getCategory().getName() : p.getName();
            if (field.toLowerCase().contains(q)) {
                result.add(p);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Категорії
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // Каталог товарів
        List<Product> catalog = new ArrayList<>();
        catalog.add(new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics));
        catalog.add(new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones));
        catalog.add(new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories));
        catalog.add(new Product(4, "Планшет", 8999.00, "Планшет 10 дюймів для навчання та розваг", electronics));
        catalog.add(new Product(5, "Чохол для смартфона", 399.00, "Захисний силіконовий чохол", accessories));

        Cart cart = new Cart();
        // САМОСТІЙНА РОБОТА №2: історія замовлень користувача
        List<Order> orderHistory = new ArrayList<>();

        try {
            while (true) {
                System.out.println("\nВиберіть опцію:");
                System.out.println("1 - Переглянути список товарів");
                System.out.println("2 - Додати товар до кошика");
                System.out.println("3 - Переглянути кошик");
                System.out.println("4 - Видалити товар з кошика");
                System.out.println("5 - Зробити замовлення");
                System.out.println("6 - Історія замовлень");
                System.out.println("7 - Пошук товарів");
                System.out.println("0 - Вийти");

                int choice = readInt(scanner, "> ");

                switch (choice) {
                    case 1:
                        for (Product p : catalog) System.out.println(p);
                        break;

                    case 2: {
                        int id = readInt(scanner, "Введіть ID товару для додавання до кошика: ");
                        Product p = findById(catalog, id);
                        if (p != null) {
                            cart.addProduct(p);
                            System.out.println("Додано: " + p.getName());
                        } else {
                            System.out.println("Товар з таким ID не знайдено");
                        }
                        break;
                    }

                    case 3:
                        System.out.println(cart);
                        break;

                    case 4: {
                        if (cart.isEmpty()) {
                            System.out.println("Кошик порожній — нічого видаляти.");
                            break;
                        }
                        System.out.println(cart);
                        int id = readInt(scanner, "Введіть ID товару для видалення з кошика: ");
                        if (cart.removeProductById(id)) {
                            System.out.println("Товар видалено з кошика.");
                        } else {
                            System.out.println("Товару з таким ID немає в кошику.");
                        }
                        break;
                    }

                    case 5:
                        if (cart.isEmpty()) {
                            System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
                        } else {
                            Order order = new Order(cart);
                            orderHistory.add(order);
                            System.out.println("Замовлення оформлено:");
                            System.out.println(order);
                            cart.clear();
                        }
                        break;

                    case 6:
                        if (orderHistory.isEmpty()) {
                            System.out.println("Історія замовлень порожня.");
                        } else {
                            System.out.println("=== Історія замовлень (" + orderHistory.size() + ") ===");
                            double sum = 0;
                            for (Order o : orderHistory) {
                                System.out.println(o);
                                System.out.println("--------------------");
                                sum += o.getTotalPrice();
                            }
                            System.out.println("Загалом витрачено: " + String.format("%.2f", sum));
                        }
                        break;

                    case 7: {
                        System.out.println("Шукати за: 1 - назвою, 2 - категорією");
                        int mode = readInt(scanner, "> ");
                        if (mode != 1 && mode != 2) {
                            System.out.println("Невідомий режим пошуку.");
                            break;
                        }
                        System.out.print("Введіть пошуковий запит: ");
                        String query = scanner.nextLine().trim();
                        if (query.isEmpty()) {
                            System.out.println("Запит не може бути порожнім.");
                            break;
                        }
                        List<Product> found = search(catalog, query, mode == 2);
                        if (found.isEmpty()) {
                            System.out.println("Нічого не знайдено.");
                        } else {
                            System.out.println("Знайдено товарів: " + found.size());
                            for (Product p : found) System.out.println(p);
                        }
                        break;
                    }

                    case 0:
                        System.out.println("Дякуємо, що використовували наш магазин!");
                        return;

                    default:
                        System.out.println("Невідома опція. Спробуйте ще раз.");
                        break;
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nВвід завершено. До побачення!");
        }
    }
}
