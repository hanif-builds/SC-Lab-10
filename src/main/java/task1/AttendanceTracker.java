package task1;

/** Simulated university module 3. */
public class AttendanceTracker {

    private final DatabaseConnectionManager connection = DatabaseConnectionManager.getInstance();

    public DatabaseConnectionManager getConnection() {
        return connection;
    }

    public void run() {
        connection.executeQuery("AttendanceTracker", "SELECT COUNT(*) FROM attendance WHERE status = 'ABSENT'");
    }
}
