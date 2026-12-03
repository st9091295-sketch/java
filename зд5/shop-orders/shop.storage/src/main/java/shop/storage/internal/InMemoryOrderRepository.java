package shop.storage.internal;

import shop.model.Order;
import shop.model.Product;
import shop.storage.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** Потокобезпечне сховище в пам'яті (read/write lock). Пакет не експортується з модуля. */
public class InMemoryOrderRepository implements OrderRepository {
    private final List<Order<? extends Product>> orders = new ArrayList<>();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    @Override
    public <T extends Product> void save(Order<T> order) {
        lock.writeLock().lock();
        try {
            orders.add(order);
        } finally {
            lock.writeLock().unlock();
        }
    }

    @Override
    public List<Order<? extends Product>> findAll() {
        lock.readLock().lock();
        try {
            return new ArrayList<>(orders);      // захисна копія
        } finally {
            lock.readLock().unlock();
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Product> List<Order<T>> findByType(Class<T> type) {
        lock.readLock().lock();
        try {
            return orders.stream()
                    .filter(o -> type.isInstance(o.getProduct()))   // перевірка типу в runtime
                    .map(o -> (Order<T>) o)                         // безпечно після isInstance
                    .collect(Collectors.toList());
        } finally {
            lock.readLock().unlock();
        }
    }

    @Override
    public List<Order<? extends Product>> findBy(Predicate<? super Order<? extends Product>> filter) {
        lock.readLock().lock();
        try {
            return orders.stream().filter(filter).collect(Collectors.toList());
        } finally {
            lock.readLock().unlock();
        }
    }

    @Override
    public int count() {
        lock.readLock().lock();
        try {
            return orders.size();
        } finally {
            lock.readLock().unlock();
        }
    }
}
