package se.kth.nstenquist.repairbikeshop.view;

import se.kth.nstenquist.repairbikeshop.model.RepairOrderObserver;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/**
 * This class prints repair orders to the file "repair-order-updates-log.txt" 
 * when a repair order has been updated in any way.
 */
public class RepairOrderLogger implements RepairOrderObserver {
    private static final String LOG_FILE_NAME = "repair-order-updates-log.txt";
    private PrintWriter logFile;

    /**
     * Creates a new instance.
     * 
     * @throws IOException
     */
    public RepairOrderLogger() throws IOException {
        logFile = new PrintWriter(new FileWriter(LOG_FILE_NAME), true);
    }

    @Override
    public void updatedRepairOrder(RepairOrderDTO updatedRepairOrder) {
        logUpdatedRepairOrder(updatedRepairOrder);
    }

    private void logUpdatedRepairOrder(RepairOrderDTO updatedRepairOrder) {
        StringBuilder repairOrderLog = new StringBuilder();
        repairOrderLog.append(getTime() + "\n");
        repairOrderLog.append("### A repair order has been updated ###\n");
        repairOrderLog.append("=======================================\n");
        repairOrderLog.append(updatedRepairOrder + "\n");
        repairOrderLog.append("=======================================\n\n");
        logFile.println(repairOrderLog);
    }

    private String getTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
        return now.format(formatter);
    }
}
