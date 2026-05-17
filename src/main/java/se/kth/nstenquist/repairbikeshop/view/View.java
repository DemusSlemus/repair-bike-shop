package se.kth.nstenquist.repairbikeshop.view;

import java.util.List;
import se.kth.nstenquist.repairbikeshop.controller.Controller;
import se.kth.nstenquist.repairbikeshop.integration.CustomerDTO;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;
import se.kth.nstenquist.repairbikeshop.integration.CustomerNotFoundException;
import se.kth.nstenquist.repairbikeshop.integration.DatabaseFailureException;
import se.kth.nstenquist.repairbikeshop.util.BugLogger;
import java.io.IOException;

/**
 * This class is a placeholder for the entire view.
 */
public class View {
    private Controller controller;
    private ErrorMessageHandler errorMsgHandler = new ErrorMessageHandler();
    private BugLogger logger;

    /**
     * Creates a new instance
     * 
     * @param controller The controller that is used for all 
     *                   operations
     */
    public View(Controller controller) throws IOException {
        this.controller = controller;
        controller.addRepairOrderObserver(new RepairOrderView());
        controller.addRepairOrderObserver(new RepairOrderLogger());
        this.logger = new BugLogger();
    }

    /**
     * Simulates user input resulting in calls to all system operations. 
     */
    public void sampleExecution() {
        try {
            CustomerDTO customer = controller.findCustomerByPhone("123-456 78 90");
            System.out.println("Result of searching for a customer: \n" + customer + "\n");

            controller.createRepairOrder("This bike is broken", "123-456 78 90");
            
            /*** NO LONGER USED METHOD *** 
            System.out.println("Result of searching for all repair orders:");
            List<RepairOrderDTO> repairOrders = controller.findAllRepairOrders();
            for (RepairOrderDTO repairOrder : repairOrders) {
                System.out.println(repairOrder);
            }
            System.out.println("");
            */

            controller.setDiagnosticResult(1, "This bike is indeed broken");

            controller.addRepairTask("Chain replacement", 
                                    "Replacement with new chain and adjustment of drivetrain", 
                                    1000, 
                                    1);
            controller.addRepairTask("Battery service", 
                                    "Replacement of fuses, contact cleaning, and BMS repair", 
                                    2000, 
                                    1);
            
            controller.setEstimatedCompletionDate("2026-05-15", 1);
            
            RepairOrderDTO nonExistingRepairOrder = controller.findRepairOrder("nonExistingNumber");
            RepairOrderDTO existingRepairOrder = controller.findRepairOrder("123-456 78 90");

            System.out.println("Result of searching for non-existing repair order: \n" + nonExistingRepairOrder + "\n");
            System.out.println("Result of searching for existing repair order: \n" + existingRepairOrder + "\n");

            System.out.println("Result of accepted repair order:");
            controller.acceptRepairOrder(1);
        } catch (CustomerNotFoundException exc) {
            errorMsgHandler.showErrorMessage("No customer with phone number: " + exc.getUnknownPhoneNumber() + " exists.");
        } catch (DatabaseFailureException exc) {
            errorMsgHandler.showErrorMessage("Could not retrieve customer information right now.");
            logger.logException(exc);
        }
    }
}
