package task2;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Campus Print Spooler Queue (Shared State) ===");

        SoftwareLab1 lab1 = new SoftwareLab1();
        NetworkingLab2 lab2 = new NetworkingLab2();

        System.out.println("\n--- Do both labs share one spooler? ---");
        System.out.println("SoftwareLab1 spooler hash  : " + System.identityHashCode(lab1.getSpooler()));
        System.out.println("NetworkingLab2 spooler hash: " + System.identityHashCode(lab2.getSpooler()));
        System.out.println("Same instance (==)         : " + (lab1.getSpooler() == lab2.getSpooler()));

        System.out.println("\n--- Submitting jobs (two from SoftwareLab1, one from NetworkingLab2) ---");
        lab1.submit("Assignment1.pdf");
        lab2.submit("NetworkDiagram.pdf");
        lab1.submit("LabReport.docx");

        System.out.println("\n--- Pending jobs seen from each lab ---");
        System.out.println("From SoftwareLab1  : " + lab1.getSpooler().getPendingJobCount());
        System.out.println("From NetworkingLab2: " + lab2.getSpooler().getPendingJobCount());

        System.out.println("\n--- Processing all jobs in FIFO order ---");
        PrintSpooler spooler = PrintSpooler.getInstance();
        while (spooler.getPendingJobCount() > 0) {
            spooler.processNextJob();
        }

        System.out.println("\nPending jobs left: " + spooler.getPendingJobCount());
    }
}
