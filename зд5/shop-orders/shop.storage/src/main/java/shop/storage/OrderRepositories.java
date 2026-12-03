package shop.storage;

import shop.storage.internal.InMemoryOrderRepository;

/** Фабрика: єдина «точка входу» до реалізації, яку інші модулі не бачать. */
public final class OrderRepositories {
    private OrderRepositories() { }

    public static OrderRepository inMemory() {
        return new InMemoryOrderRepository();
    }
}
