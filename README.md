# SC-Lab-9: Creational Design Patterns - The Singleton Pattern

**Course:** Software Construction (Fall 2026), UET Abbottabad Campus
**Instructor:** Engr. Rizwan Shah
**Author:** Hanif Ullah

This lab builds centralized, thread-safe Singleton components that prevent duplicate resource allocation
and keep shared state consistent across modules.

## Project structure (Maven)

```
pom.xml
src/main/java/
├── task1/                      Lab Task 1 - Lazy Singleton
│   ├── DatabaseConnectionManager.java
│   ├── StudentPortal.java, FeeBillingService.java, AttendanceTracker.java
│   └── Main.java
├── task2/                      Lab Task 2 - Shared state
│   ├── PrintSpooler.java
│   ├── SoftwareLab1.java, NetworkingLab2.java
│   └── Main.java
└── task3/                      Lab Task 3 - Thread safety
    ├── naive/                  AuditLogger without synchronization + Main (shows the race condition)
    └── fixed/                  AuditLogger with volatile + Double-Checked Locking + Main
```

## Task descriptions

### Lab Task 1 - Centralized Database Connection Manager (Lazy Singleton)
`DatabaseConnectionManager` has a private constructor, a static counter of constructor calls, and
`executeQuery(moduleName, sql)`. The instance is created lazily on the first `getInstance()` call.
`Main` starts three simulated modules (`StudentPortal`, `FeeBillingService`, `AttendanceTracker`), prints
`System.identityHashCode()` for each reference, runs one query from each, and proves with `==` that only
one connection object exists (the constructor ran exactly once).

### Lab Task 2 - Campus Print Spooler Queue
`PrintSpooler` is a Singleton that wraps a `Queue<String>` (`LinkedList`) with `addPrintJob`,
`processNextJob` and `getPendingJobCount`. `SoftwareLab1` and `NetworkingLab2` both obtain the spooler,
submit jobs, and the jobs are processed in FIFO order from one shared queue, with none lost or overwritten.
This one uses eager initialization, and its methods are `synchronized` because `LinkedList` is not thread-safe.

### Lab Task 3 - Exposing and Fixing Race Conditions
`task3/naive/AuditLogger` is a lazy Singleton with no synchronization and a `Thread.sleep(50)` before
`new AuditLogger()`. Five threads call `getInstance()` at the same time and receive several different
instances (different hash codes). `task3/fixed/AuditLogger` uses a `volatile` field and Double-Checked
Locking, and all five threads receive the same instance.

## How to run

### In NetBeans
1. File -> Open Project -> select the folder that contains `pom.xml`.
2. Expand **Source Packages**, right-click a `Main.java` and choose **Run File**:
   `task1/Main.java`, `task2/Main.java`, `task3/naive/Main.java`, `task3/fixed/Main.java`.

### From the command line (JDK 17+)
```
mvn compile
java -cp target/classes task1.Main
java -cp target/classes task2.Main
java -cp target/classes task3.naive.Main
java -cp target/classes task3.fixed.Main
```
