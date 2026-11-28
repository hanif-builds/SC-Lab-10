package task2;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Eager Singleton: the instance is created once, when the class is loaded.
 * The JVM guarantees class loading is thread-safe, so no locking is needed in getInstance().
 * Every lab shares this one queue, so jobs are never lost or overwritten.
 */
public class PrintSpooler {

    private static final PrintSpooler INSTANCE = new PrintSpooler();

    private final Queue<String> pendingJobs = new LinkedList<>();

    private PrintSpooler() {
    }

    public static PrintSpooler getInstance() {
        return INSTANCE;
    }

    // LinkedList is not thread-safe, so the methods that touch it are synchronized.
    public synchronized void addPrintJob(String labName, String documentName) {
        pendingJobs.add(labName + " -> " + documentName);
        System.out.println("Queued   : " + labName + " -> " + documentName
                + "   (pending jobs: " + pendingJobs.size() + ")");
    }

    /** Removes and prints the oldest job (FIFO). Returns null when the queue is empty. */
    public synchronized String processNextJob() {
        String job = pendingJobs.poll();
        if (job == null) {
            System.out.println("Spooler  : no pending jobs");
        } else {
            System.out.println("Printing : " + job + "   (pending jobs: " + pendingJobs.size() + ")");
        }
        return job;
    }

    public synchronized int getPendingJobCount() {
        return pendingJobs.size();
    }
}
