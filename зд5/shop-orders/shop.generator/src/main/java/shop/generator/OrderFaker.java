package shop.generator;

import com.github.javafaker.Faker;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.Product;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Наповнює об'єкти випадковими даними (JavaFaker) та будує їх через Lombok-білдери. */
public class OrderFaker {
    private final Faker faker = new Faker(Locale.ENGLISH);
    private final AtomicLong productIds = new AtomicLong(1000);
    private final AtomicLong orderIds = new AtomicLong(1);

    public Electronics electronics() {
        return Electronics.builder()
                .id(productIds.incrementAndGet())
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 50, 3000))
                .brand(faker.company().name())
                .warrantyMonths(faker.number().numberBetween(6, 37))
                .build();
    }

    public Clothing clothing() {
        return Clothing.builder()
                .id(productIds.incrementAndGet())
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 10, 400))
                .size(faker.options().option("XS", "S", "M", "L", "XL"))
                .color(faker.color().name())
                .material(faker.commerce().material())
                .build();
    }

    /** Узагальнений метод: будує замовлення для будь-якого підтипу Product. */
    public <T extends Product> Order<T> orderFor(T product) {
        return new Order<>(orderIds.getAndIncrement(), faker.name().fullName(),
                product, faker.number().numberBetween(1, 8));
    }

    public List<Order<Electronics>> electronicsOrders(int count) {
        return Stream.generate(this::electronics)
                .limit(count)
                .map(this::orderFor)                    // посилання на узагальнений метод
                .collect(Collectors.toList());
    }

    public List<Order<Clothing>> clothingOrders(int count) {
        return Stream.generate(this::clothing)
                .limit(count)
                .map(this::orderFor)
                .collect(Collectors.toList());
    }
}
