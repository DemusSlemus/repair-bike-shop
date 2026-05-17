package se.kth.nstenquist.repairbikeshop.integration;

/**
 * Thrown when searching for a customer that does not exist in the customer registry
 */
public class CustomerNotFoundException extends Exception {
    private final String unknownPhoneNumber;

    /**
     * Creates a new instance with a message specifying that a customer with the
     * given phone number does not exist.
     * 
     * @param unknownPhoneNumber The unknown phone number.
     */
    public CustomerNotFoundException(String unknownPhoneNumber) {
        super("Customer with phoneNumber: " + unknownPhoneNumber + " does not exist in customer registry");
        this.unknownPhoneNumber = unknownPhoneNumber;
    }

    /**
     * @return The unknown phone number.
     */
    public String getUnknownPhoneNumber() {
        return unknownPhoneNumber;
    }
}
