package task1;

/** Simulated university module 2. */
public class FeeBillingService {

    private final DatabaseConnectionManager connection = DatabaseConnectionManager.getInstance();

    public DatabaseConnectionManager getConnection() {
        return connection;
    }

    public void run() {
        connection.executeQuery("FeeBillingService", "SELECT SUM(amount) FROM fee_challans WHERE paid = false");
    }
}
