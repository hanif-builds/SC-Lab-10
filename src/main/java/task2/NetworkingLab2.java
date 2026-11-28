package task2;

/** Simulated client: the Networking Lab. */
public class NetworkingLab2 {

    private final PrintSpooler spooler = PrintSpooler.getInstance();

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submit(String documentName) {
        spooler.addPrintJob("NetworkingLab2", documentName);
    }
}
