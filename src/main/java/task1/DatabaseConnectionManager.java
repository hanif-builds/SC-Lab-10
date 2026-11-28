package task1;

/**
 * Lazy Singleton: the one and only database connection manager.
 * The instance is created the first time getInstance() is called, not when the class loads.
 */
public class DatabaseConnectionManager {

    private static DatabaseConnectionManager instance;
    private static int constructorCallCount = 0;

    // Private constructor: no other class can write "new DatabaseConnectionManager()".
    private DatabaseConnectionManager() {
        constructorCallCount++;
        System.out.println("Opening a database connection... (constructor call #" + constructorCallCount + ")");
    }

    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    public static int getConstructorCallCount() {
        return constructorCallCount;
    }

    public void executeQuery(String moduleName, String sql) {
        System.out.println("[" + moduleName + "] executing: " + sql);
    }
}
