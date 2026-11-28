package task2;

/** Simulated client: the Software Lab. */
public class SoftwareLab1 {

    private final PrintSpooler spooler = PrintSpooler.getInstance();

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submit(String documentName) {
        spooler.addPrintJob("SoftwareLab1", documentName);
    }
}
