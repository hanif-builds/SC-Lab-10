package task3.naive;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Lab Task 3 (BEFORE the fix): naive lazy Singleton ===\n");

        Set<Integer> hashCodes = ConcurrentHashMap.newKeySet();
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                AuditLogger logger = AuditLogger.getInstance();
                int hash = System.identityHashCode(logger);
                hashCodes.add(hash);
                System.out.println(Thread.currentThread().getName() + " got instance with hash " + hash);
            }, "Thread-" + (i + 1));
        }

        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("\nInstances created      : " + AuditLogger.getCreatedCount());
        System.out.println("Distinct hash codes    : " + hashCodes.size());
        System.out.println(hashCodes.size() > 1
                ? "RACE CONDITION: more than one Singleton instance exists!"
                : "Only one instance this time (the race did not show up).");
    }
}
