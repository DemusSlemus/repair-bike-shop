package se.kth.nstenquist.repairbikeshop.integration;

/**
 * Thrown when the database could not be reached.
 */
public class DatabaseFailureException extends Exception {
    
    /**
     * Creates a new instance with a message describing the failure.
     * 
     * @param message The message describing what went wrong.
     */
    public DatabaseFailureException(String message) {
        super(message);
    }
}
