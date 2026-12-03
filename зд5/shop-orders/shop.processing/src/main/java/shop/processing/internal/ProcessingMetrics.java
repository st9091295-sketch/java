package shop.processing.internal;

import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;

/** Потокобезпечні лічильники. Пакет експортується лише модулю shop.concurrency. */
public final class ProcessingMetrics {
    private final LongAdder processed = new LongAdder();
    private final LongAdder failed = new LongAdder();
    private final DoubleAdder revenue = new DoubleAdder();

    public void recordSuccess(double amount) {
        processed.increment();
        revenue.add(amount);
    }

    public void recordFailure() { failed.increment(); }

    public long processed() { return processed.sum(); }
    public long failed() { return failed.sum(); }
    public double revenue() { return revenue.sum(); }
}
