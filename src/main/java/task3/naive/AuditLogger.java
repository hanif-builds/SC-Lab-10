package task3.naive;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * NAIVE lazy Singleton: no synchronization, so it is NOT thread-safe.
 * Thread.sleep(50) imitates slow initialization and makes the race condition easy to see.
 */
public class AuditLogger {

    private static AuditLogger instance;
    private static final AtomicInteger createdCount = new AtomicInteger();

    private AuditLogger() {
        createdCount.incrementAndGet();
        System.out.println("  AuditLogger created by " + Thread.currentThread().getName());
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                 // every thread can pass this check at the same time
            try {
                Thread.sleep(50);               // simulated initialization latency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            instance = new AuditLogger();
        }
        return instance;
    }

    public static int getCreatedCount() {
        return createdCount.get();
    }
}
