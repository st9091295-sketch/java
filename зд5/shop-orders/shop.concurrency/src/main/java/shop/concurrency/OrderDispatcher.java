package shop.concurrency;

import shop.model.Order;
import shop.model.Product;
import shop.processing.OrderProcessingException;
import shop.processing.internal.ProcessingMetrics;   // дозволено кваліфікованим експортом

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/** Пул потоків, що розподіляє замовлення між воркерами та збирає статистику. */
public class OrderDispatcher implements AutoCloseable {
    private final ExecutorService pool;
    private final ProcessingMetrics metrics = new ProcessingMetrics();

    public OrderDispatcher(int threads) {
        AtomicInteger counter = new AtomicInteger();
        // Лямбда як ThreadFactory: даємо воркерам зрозумілі імена
        ThreadFactory factory = r -> new Thread(r, "order-worker-" + counter.incrementAndGet());
        this.pool = Executors.newFixedThreadPool(threads, factory);
    }

    /** Асинхронно обробляє одне замовлення переданим обробником (напр., processor::process). */
    public <T extends Product> CompletableFuture<Order<T>> submit(OrderHandler<T> handler, Order<T> order) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                simulateWork();
                Order<T> done = handler.handle(order);
                metrics.recordSuccess(done.getFinalPrice());
                System.out.printf("[%s] оброблено %s%n", Thread.currentThread().getName(), done);
                return done;
            } catch (OrderProcessingException e) {
                metrics.recordFailure();
                System.out.printf("[%s] ПОМИЛКА: %s%n", Thread.currentThread().getName(), e.getMessage());
                throw new CompletionException(e);        // checked → unchecked для CompletableFuture
            }
        }, pool);
    }

    public <T extends Product> List<CompletableFuture<Order<T>>> submitAll(OrderHandler<T> handler,
                                                                            Collection<Order<T>> orders) {
        return orders.stream()
                .map(o -> submit(handler, o))
                .collect(Collectors.toList());
    }

    /** Чекає завершення всіх задач (успішних і невдалих). */
    public void awaitAll(List<? extends CompletableFuture<?>> futures) {
        CompletableFuture.allOf(futures.toArray(new CompletableFuture<?>[0]))
                .handle((v, ex) -> null)
                .join();
    }

    public long processedCount() { return metrics.processed(); }
    public long failedCount() { return metrics.failed(); }
    public double revenue() { return metrics.revenue(); }

    private void simulateWork() {
        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void close() {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) pool.shutdownNow();
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
