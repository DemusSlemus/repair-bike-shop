package se.kth.nstenquist.repairbikeshop.view;

/**
 * This class is responible for showing error messages to the user. 
 */
public class ErrorMessageHandler {
    
    /**
     * Prints the specified error message.
     * 
     * @param message The error message.
     */
    void showErrorMessage(String message) {
        StringBuilder errorMessage = new StringBuilder();
        errorMessage.append("ERROR: ");
        errorMessage.append(message);
        System.out.println(errorMessage);
    }
}
