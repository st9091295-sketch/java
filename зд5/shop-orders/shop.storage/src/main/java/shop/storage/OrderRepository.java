package shop.storage;

import shop.model.Order;
import shop.model.Product;

import java.util.List;
import java.util.function.Predicate;

/** Сховище замовлень будь-яких типів товарів. Узагальнені методи з обмеженням T extends Product. */
public interface OrderRepository {

    <T extends Product> void save(Order<T> order);

    List<Order<? extends Product>> findAll();

    /** Усі замовлення, товар яких належить типу T (або його підтипу). */
    <T extends Product> List<Order<T>> findByType(Class<T> type);

    /** Фільтрація довільним предикатом (лямбда). */
    List<Order<? extends Product>> findBy(Predicate<? super Order<? extends Product>> filter);

    int count();
}
