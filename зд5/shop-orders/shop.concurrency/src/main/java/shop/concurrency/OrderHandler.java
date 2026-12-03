package shop.concurrency;

import shop.model.Order;
import shop.model.Product;
import shop.processing.OrderProcessingException;

/** Функціональний інтерфейс: сюди підходить посилання на метод processor::process. */
@FunctionalInterface
public interface OrderHandler<T extends Product> {
    Order<T> handle(Order<T> order) throws OrderProcessingException;
}
