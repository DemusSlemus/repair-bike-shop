package se.kth.nstenquist.repairbikeshop.integration;

/**
 * The interface to the printer, used for all printouts initiated by this
 * program.
 */
public class Printer {

    /**
     * Prints the repair order to <code>System.out<code>.
     * 
     * @param repairOrder The repair order to be printed.
     */
    public void printRepairOrder(RepairOrderDTO repairOrder) {
        System.out.println("### Repair order specifications printout ###");
        printLine();
        System.out.println(repairOrder);
        printLine();
        System.out.println("");
    }

    private void printLine() {
        System.out.println("============================================");
    }
}
