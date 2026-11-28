package task1;

/** Simulated university module 1. */
public class StudentPortal {

    private final DatabaseConnectionManager connection = DatabaseConnectionManager.getInstance();

    public DatabaseConnectionManager getConnection() {
        return connection;
    }

    public void run() {
        connection.executeQuery("StudentPortal", "SELECT * FROM students WHERE id = 101");
    }
}
