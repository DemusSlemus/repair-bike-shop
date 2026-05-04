package se.kth.nstenquist.repairbikeshop.view;

import java.util.List;
import se.kth.nstenquist.repairbikeshop.controller.Controller;
import se.kth.nstenquist.repairbikeshop.integration.CustomerDTO;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;

/**
 * This class is a placeholder for the entire view.
 */
public class View {
    private Controller controller;

    /**
     * Creates a new instance
     * 
     * @param controller The controller that is used for all 
     *                   operations
     */
    public View(Controller controller) {
        this.controller = controller;
    }

    /**
     * Simulates user input resulting in calls to all system operations. 
     */
    public void sampleExecution() {
        CustomerDTO nonExistingCustomer = controller.findCustomerByPhone("nonExistingNumber");
        CustomerDTO existingCustomer = controller.findCustomerByPhone("123-456 78 90");

        System.out.println("Result of searching for a non-existing customer: \n" + nonExistingCustomer + "\n");
        System.out.println("Result of searching for existing customer: \n" + existingCustomer + "\n");

        controller.createRepairOrder("This bike is broken", "123-456 78 90");
        System.out.println("A repair order has been created!\n");

        System.out.println("Result of searching for all repair orders:");
        List<RepairOrderDTO> repairOrders = controller.findAllRepairOrders();
        for (RepairOrderDTO repairOrder : repairOrders) {
            System.out.println(repairOrder);
        }

        controller.setDiagnosticResult(1, "This bike is indeed broken");
        System.out.print("Diagnostic report has been set!\n\n");
        controller.addRepairTask("Chain replacement", 
                                 "Replacement with new chain and adjustment of drivetrain", 
                                 400, 
                                 1);
        System.out.print("A repair task has been added!\n\n");
        controller.addRepairTask("Battery service", 
                                 "Replacement of fuses, contact cleaning, and BMS repair", 
                                 600, 
                                 1);
        System.out.print("A repair task has been added!\n\n");
        controller.setEstimatedCompletionDate("2026-05-15", 1);
        System.out.print("Estimated completion date has been set!\n\n");
        
        RepairOrderDTO nonExistingRepairOrder = controller.findRepairOrder("nonExistingNumber");
        RepairOrderDTO existingRepairOrder = controller.findRepairOrder("123-456 78 90");

        System.out.println("Result of searching for non-existing repair order: \n" + nonExistingRepairOrder + "\n");
        System.out.println("Result of searching for existing repair order: \n" + existingRepairOrder + "\n");

        System.out.println("Result of accepted repair order:");
        controller.acceptRepairOrder(1);
    }
}
