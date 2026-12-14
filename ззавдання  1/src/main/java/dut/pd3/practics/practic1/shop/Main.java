package dut.pd3.practics.practic1.shop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Головний клас: консольний інтернет-магазин.
 * Дозволяє переглядати каталог, додавати/видаляти товари в кошику,
 * оформлювати замовлення, переглядати історію замовлень і шукати товари.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Category> categories = new ArrayList<>();
    private static final List<Product> catalog = new ArrayList<>();
    private static final List<Order> orderHistory = new ArrayList<>(); // Історія замовлень
    private static final Cart cart = new Cart();

    public static void main(String[] args) {
        initCatalog();

        while (true) {
            System.out.println("\n========= ІНТЕРНЕТ-МАГАЗИН =========");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Додати товар до кошика");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Видалити товар з кошика");
            System.out.println("5 - Зробити замовлення");
            System.out.println("6 - Історія замовлень");
            System.out.println("7 - Пошук товарів за назвою");
            System.out.println("8 - Пошук товарів за категорією");
            System.out.println("0 - Вийти");
            System.out.print("Ваш вибір: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    showCatalog();
                    break;
                case 2:
                    addToCart();
                    break;
                case 3:
                    System.out.println(cart);
                    break;
                case 4:
                    removeFromCart();
                    break;
                case 5:
                    makeOrder();
                    break;
                case 6:
                    showOrderHistory();
                    break;
                case 7:
                    searchByName();
                    break;
                case 8:
                    searchByCategory();
                    break;
                case 0:
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
                    break;
            }
        }
    }

    // Створення категорій і товарів
    private static void initCatalog() {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");
        Category clothes = new Category(4, "Одяг");
        categories.add(electronics);
        categories.add(smartphones);
        categories.add(accessories);
        categories.add(clothes);

        catalog.add(new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук для роботи та ігор", electronics));
        catalog.add(new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном та високою автономністю", smartphones));
        catalog.add(new Product(3, "Навушники", 2499.00, "Бездротові навушники з шумозаглушенням", accessories));
        catalog.add(new Product(4, "Монітор", 7499.00, "27-дюймовий монітор з роздільною здатністю 2K", electronics));
        catalog.add(new Product(5, "Чохол для смартфона", 399.00, "Силіконовий чохол", accessories));
        catalog.add(new Product(6, "Футболка", 549.00, "Бавовняна футболка, розмір M", clothes));
    }

    // 1. Перегляд каталогу
    private static void showCatalog() {
        System.out.println("Каталог товарів:");
        for (Product product : catalog) {
            System.out.println(product);
        }
    }

    // 2. Додавання товару до кошика
    private static void addToCart() {
        System.out.print("Введіть ID товару для додавання до кошика: ");
        int id = readInt();
        Product product = findProductById(id);
        if (product != null) {
            cart.addProduct(product);
            System.out.println("Товар \"" + product.getName() + "\" додано до кошика.");
        } else {
            System.out.println("Товар з таким ID не знайдено.");
        }
    }

    // 4. Видалення товару з кошика (самостійна робота)
    private static void removeFromCart() {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній.");
            return;
        }
        System.out.println(cart);
        System.out.print("Введіть ID товару для видалення з кошика: ");
        int id = readInt();
        if (cart.removeProductById(id)) {
            System.out.println("Товар видалено з кошика.");
        } else {
            System.out.println("Товару з таким ID немає в кошику.");
        }
    }

    // 5. Оформлення замовлення
    private static void makeOrder() {
        if (cart.isEmpty()) {
            System.out.println("Кошик порожній. Додайте товари перед оформленням замовлення.");
        } else {
            Order order = new Order(cart);
            orderHistory.add(order); // зберігаємо в історію
            System.out.println("Замовлення оформлено:");
            System.out.println(order);
            cart.clear();
        }
    }

    // 6. Історія замовлень (самостійна робота)
    private static void showOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println("Історія замовлень порожня.");
            return;
        }
        System.out.println("Історія замовлень:");
        for (Order order : orderHistory) {
            System.out.println("------------------------------------");
            System.out.println(order);
        }
    }

    // 7. Пошук за назвою (самостійна робота)
    private static void searchByName() {
        System.out.print("Введіть назву (або її частину): ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (Product product : catalog) {
            if (product.getName().toLowerCase().contains(query)) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Товарів не знайдено.");
        }
    }

    // 8. Пошук за категорією (самостійна робота)
    private static void searchByCategory() {
        System.out.println("Доступні категорії:");
        for (Category category : categories) {
            System.out.println(category);
        }
        System.out.print("Введіть ID або назву категорії: ");
        String query = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for (Product product : catalog) {
            Category c = product.getCategory();
            if (String.valueOf(c.getId()).equals(query) || c.getName().toLowerCase().contains(query)) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Товарів у цій категорії не знайдено.");
        }
    }

    // Пошук товару в каталозі за ID
    private static Product findProductById(int id) {
        for (Product product : catalog) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    // Безпечне зчитування цілого числа (не падає при введенні тексту)
    private static int readInt() {
        while (true) {
            if (!scanner.hasNextLine()) {
                return 0; // кінець вводу — вихід
            }
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Введіть число: ");
            }
        }
    }
}
