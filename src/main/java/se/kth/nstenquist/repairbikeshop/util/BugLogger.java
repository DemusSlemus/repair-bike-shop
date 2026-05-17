package se.kth.nstenquist.repairbikeshop.util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

/**
 * This class is responsible for creating the log.
 */
public class BugLogger {
    private static final String FILE_NAME = "repair-bike-shop-log.txt";
    private PrintWriter logFile;

    /**
     * Creates a new instance.
     * 
     * @throws IOException 
     */
    public BugLogger() throws IOException {
        logFile = new PrintWriter(new FileWriter(FILE_NAME), true);
    }

    /**
     * Writes a log entry describing a thrown exception.
     * 
     * @param exc The thrown exception.
     */
    public void logException(Exception exc) {
        StringBuilder errorMsgLog = new StringBuilder();
        errorMsgLog.append("An exception was thrown at ");
        errorMsgLog.append(getTime() + ": ");
        errorMsgLog.append(exc.getMessage());
        logFile.println(errorMsgLog);
        exc.printStackTrace(logFile);
        logFile.println("\n");
    }

    private String getTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
        return now.format(formatter);
    }
}
