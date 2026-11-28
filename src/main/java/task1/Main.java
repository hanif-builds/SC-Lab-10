package task1;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Centralized Database Connection Manager (Lazy Singleton) ===");

        System.out.println("\n--- Starting the three modules ---");
        StudentPortal portal = new StudentPortal();
        FeeBillingService billing = new FeeBillingService();
        AttendanceTracker attendance = new AttendanceTracker();

        DatabaseConnectionManager a = portal.getConnection();
        DatabaseConnectionManager b = billing.getConnection();
        DatabaseConnectionManager c = attendance.getConnection();

        System.out.println("\n--- Identity hash codes ---");
        System.out.println("StudentPortal       : " + System.identityHashCode(a));
        System.out.println("FeeBillingService   : " + System.identityHashCode(b));
        System.out.println("AttendanceTracker   : " + System.identityHashCode(c));

        System.out.println("\n--- One query from each module ---");
        portal.run();
        billing.run();
        attendance.run();

        System.out.println("\n--- Proof that only one connection object exists ---");
        System.out.println("StudentPortal == FeeBillingService   : " + (a == b));
        System.out.println("FeeBillingService == AttendanceTracker: " + (b == c));
        System.out.println("StudentPortal == AttendanceTracker    : " + (a == c));
        System.out.println("Constructor executed " + DatabaseConnectionManager.getConstructorCallCount() + " time(s)");
    }
}
