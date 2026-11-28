package task3.fixed;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * FIXED lazy Singleton using volatile + Double-Checked Locking.
 * The same Thread.sleep(50) is kept to prove the fix works even with slow initialization.
 */
public class AuditLogger {

    // volatile: a thread can never see a half-constructed object, and writes are visible to all threads.
    private static volatile AuditLogger instance;
    private static final AtomicInteger createdCount = new AtomicInteger();

    private AuditLogger() {
        createdCount.incrementAndGet();
        System.out.println("  AuditLogger created by " + Thread.currentThread().getName());
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                       // 1st check: no lock once the instance exists (fast)
            synchronized (AuditLogger.class) {        // only one thread at a time can enter
                if (instance == null) {               // 2nd check: a waiting thread must not create it again
                    try {
                        Thread.sleep(50);             // simulated initialization latency
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    instance = new AuditLogger();
                }
            }
        }
        return instance;
    }

    public static int getCreatedCount() {
        return createdCount.get();
    }
}
