package shop.processing;

import shop.model.Order;
import shop.model.OrderStatus;
import shop.model.Product;
import shop.storage.OrderRepository;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

/**
 * Узагальнений обробник замовлень на товари типу T.
 * <p>{@code T extends Product} — обробляти можна лише Product та його підтипи.
 * Правила (валідація, знижка) передаються ззовні лямбда-виразами.
 */
public class OrderProcessor<T extends Product> {
    private final Class<T> productType;                    // «type token» — зберігає T у runtime
    private final Predicate<Order<T>> validator;           // лямбда: чи коректне замовлення
    private final ToDoubleFunction<Order<T>> discountPolicy; // лямбда: частка знижки 0..1
    private final Consumer<Order<T>> saver;                // посилання на метод repository::save

    public OrderProcessor(Class<T> productType,
                          OrderRepository repository,
                          Predicate<Order<T>> validator,
                          ToDoubleFunction<Order<T>> discountPolicy) {
        this.productType = productType;
        this.validator = validator;
        this.discountPolicy = discountPolicy;
        this.saver = repository::save;                     // method reference на узагальнений метод
    }

    /** Основний конвеєр: перевірка типу → валідація → знижка → збереження. Потокобезпечний. */
    public Order<T> process(Order<T> order) throws OrderProcessingException {
        if (order == null) {
            throw new InvalidOrderException("Замовлення не може бути null");
        }
        Product product = order.getProduct();
        if (!productType.isInstance(product)) {
            throw new UnsupportedProductTypeException(productType, product.getClass());
        }
        if (!validator.test(order)) {
            order.setStatus(OrderStatus.REJECTED);
            throw new InvalidOrderException("Замовлення #" + order.getId() + " (" + product.getName()
                    + ") не пройшло валідацію");
        }
        order.setStatus(OrderStatus.VALIDATED);

        double discount = discountPolicy.applyAsDouble(order);
        order.setFinalPrice(Math.round(order.getTotal() * (1 - discount) * 100.0) / 100.0);
        order.setStatus(OrderStatus.PRICED);

        saver.accept(order);
        order.setStatus(OrderStatus.PROCESSED);
        return order;
    }

    /**
     * Обробка замовлення, тип якого відомий лише в runtime (Order<?>).
     * Некоректний тип перетворюється на UnsupportedProductTypeException, а не «просочується» як ClassCastException.
     */
    @SuppressWarnings("unchecked")
    public Order<T> processUnchecked(Order<?> order) throws OrderProcessingException {
        try {
            productType.cast(order.getProduct());          // кине ClassCastException при невідповідності
            return process((Order<T>) order);              // unchecked-каст безпечний після перевірки вище
        } catch (ClassCastException e) {
            throw new UnsupportedProductTypeException(productType, order.getProduct().getClass(), e);
        }
    }

    public Class<T> getProductType() { return productType; }
}
