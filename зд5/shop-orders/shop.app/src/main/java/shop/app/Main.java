package shop.app;

import shop.concurrency.OrderDispatcher;
import shop.generator.OrderFaker;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.Product;
import shop.processing.OrderProcessingException;
import shop.processing.OrderProcessor;
import shop.processing.UnsupportedProductTypeException;
import shop.storage.OrderRepositories;
import shop.storage.OrderRepository;
// import shop.storage.internal.InMemoryOrderRepository;
//   ^ НЕ скомпілюється: пакет shop.storage.internal не експортується модулем shop.storage

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        OrderRepository repository = OrderRepositories.inMemory();
        OrderFaker faker = new OrderFaker();

        // Правила обробки задаються лямбда-виразами
        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(
                Electronics.class, repository,
                o -> o.getQuantity() <= 5 && o.getProduct().getWarrantyMonths() >= 12,   // валідація
                o -> o.getQuantity() >= 3 ? 0.10 : 0.0);                                // знижка

        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(
                Clothing.class, repository,
                o -> o.getQuantity() <= 5,
                o -> o.getTotal() > 500 ? 0.15 : 0.0);

        List<Order<Electronics>> electronicsOrders = faker.electronicsOrders(10);
        List<Order<Clothing>> clothingOrders = faker.clothingOrders(10);

        System.out.println("=== Багатопотокова обробка (4 потоки) ===");
        try (OrderDispatcher dispatcher = new OrderDispatcher(4)) {
            // processor::process — посилання на метод, що відповідає OrderHandler<T>
            List<CompletableFuture<Order<Electronics>>> ef =
                    dispatcher.submitAll(electronicsProcessor::process, electronicsOrders);
            List<CompletableFuture<Order<Clothing>>> cf =
                    dispatcher.submitAll(clothingProcessor::process, clothingOrders);

            dispatcher.awaitAll(Stream.concat(ef.stream(), cf.stream()).collect(Collectors.toList()));

            System.out.printf("%nУспішно: %d, з помилками: %d, виручка: %.2f%n",
                    dispatcher.processedCount(), dispatcher.failedCount(), dispatcher.revenue());
        }

        System.out.println("\n=== Звіти зі сховища (лямбди та method references) ===");
        System.out.println("Збережено замовлень: " + repository.count());

        Map<String, Long> byCategory = repository.findAll().stream()
                .collect(Collectors.groupingBy(o -> o.getProduct().category(), TreeMap::new, Collectors.counting()));
        System.out.println("За категоріями: " + byCategory);

        List<Order<Electronics>> savedElectronics = repository.findByType(Electronics.class);
        Map<String, Double> revenueByBrand = savedElectronics.stream()
                .collect(Collectors.groupingBy(o -> o.getProduct().getBrand(), TreeMap::new,
                        Collectors.summingDouble(Order::getFinalPrice)));
        System.out.println("Виручка електроніки за брендами: " + revenueByBrand);

        System.out.println("Замовлення дорожче 1000:");
        repository.findBy(o -> o.getFinalPrice() > 1000)
                .stream()
                .sorted((a, b) -> Double.compare(b.getFinalPrice(), a.getFinalPrice()))
                .forEach(System.out::println);

        System.out.println("\n=== Обробка виключень, пов'язаних з узагальненнями ===");
        Order<Clothing> clothingOrder = faker.orderFor(faker.clothing());
        // electronicsProcessor.process(clothingOrder);   // помилка КОМПІЛЯЦІЇ: Order<Clothing> ≠ Order<Electronics>
        try {
            electronicsProcessor.processUnchecked(clothingOrder);   // тип відомий лише в runtime
        } catch (UnsupportedProductTypeException e) {
            System.out.println("Перехоплено: " + e.getMessage()
                    + " [очікувано=" + e.getExpected().getSimpleName()
                    + ", отримано=" + e.getActual().getSimpleName() + "]");
        } catch (OrderProcessingException e) {
            System.out.println("Інша помилка обробки: " + e.getMessage());
        }

        try {
            electronicsProcessor.process(null);
        } catch (OrderProcessingException e) {
            System.out.println("Перехоплено: " + e.getMessage());
        }
    }
}
