package se.kth.nstenquist.repairbikeshop.controller;

import java.util.List;
import java.util.ArrayList;
import se.kth.nstenquist.repairbikeshop.integration.RegistryCreator;
import se.kth.nstenquist.repairbikeshop.integration.Printer;
import se.kth.nstenquist.repairbikeshop.integration.CustomerRegistry;
import se.kth.nstenquist.repairbikeshop.integration.DatabaseFailureException;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderRegistry;
import se.kth.nstenquist.repairbikeshop.integration.CustomerDTO;
import se.kth.nstenquist.repairbikeshop.integration.CustomerNotFoundException;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;
import se.kth.nstenquist.repairbikeshop.model.Customer;
import se.kth.nstenquist.repairbikeshop.model.RepairOrder;
import se.kth.nstenquist.repairbikeshop.model.RepairOrderObserver;

/**
 * This is the applications only controller class. All calls to the model
 * pass through here. 
 */
public class Controller {
    private CustomerRegistry customerRegistry;
    private RepairOrderRegistry repairOrderRegistry;
    private Printer printer;
    private List<RepairOrderObserver> repairOrderObservers = new ArrayList<>();

    /**
     * Creates a new instance.
     * 
     * @param regCreator Used to get all classes that handle database calls.
     * @param printer    Interface to printer.
     */
    public Controller(RegistryCreator regCreator, Printer printer) {
        this.customerRegistry = regCreator.getCustomerRegistry();
        this.repairOrderRegistry = regCreator.getRepairOrderRegistry();
        this.printer = printer;
    }

    /**
     * Searches for a customer by phone number.
     * 
     * @param phoneNumber The searched phone number. 
     * @return            Either a <code>CustomerDTO> containing the 
     *                    found customers details, or null.
     */
    public CustomerDTO findCustomerByPhone(String phoneNumber) 
        throws CustomerNotFoundException, DatabaseFailureException {
            
        return customerRegistry.findCustomerByPhoneDTO(phoneNumber);
    }

    /**
     * Creates a new repair order instance and stores it in the registry 
     * for repair orders. 
     * 
     * @param problemDescr The customers description of the problem.
     * @param phoneNumber  The customers phone number.
     */
    public void createRepairOrder(String problemDescr, String phoneNumber) {
        Customer customer = customerRegistry.findCustomerByPhone(phoneNumber);
        RepairOrder repairOrder = new RepairOrder(problemDescr, customer);
        repairOrder.addRepairOrderObservers(repairOrderObservers);
        repairOrderRegistry.storeRepairOrder(repairOrder);
    }

    /**
     * Returns all the repair orders in the registry as list of DTOs.
     * 
     * @return The list of repair orders.
     */
    public List<RepairOrderDTO> findAllRepairOrders() {
        return repairOrderRegistry.findAllRepairOrders();
    }

    /**
     * Sets the diagnostic result on a particular repair order.
     * 
     * @param repairOrderId         The ID for the repair order to be set.
     * @param diagnosticReportDescr The diagnostic description from the 
     *                              technician. 
     */
    public void setDiagnosticResult(int repairOrderId, String diagnosticReportDescr) {
        RepairOrder repairOrder = repairOrderRegistry.findRepairOrderById(repairOrderId);
        repairOrder.setDiagnosticResult(diagnosticReportDescr);
    }

    /**
     * Adds a new repair task to a particular repair order.
     * 
     * @param name          The name of the repair task.
     * @param description   The description of the repair task.
     * @param cost          The cost of the repair task. 
     * @param repairOrderId The ID of the particular repair order.
     */
    public void addRepairTask(String name, String description, double cost, int repairOrderId) {
        RepairOrder repairOrder = repairOrderRegistry.findRepairOrderById(repairOrderId);
        repairOrder.addRepairTask(name, description, cost);
    }

    /**
     * Sets the estimated completion date of a particular repair order.
     * 
     * @param date          The estimated completion date.
     * @param repairOrderId The ID of the particular repair order.
     */
    public void setEstimatedCompletionDate(String date, int repairOrderId) {
        RepairOrder repairOrder = repairOrderRegistry.findRepairOrderById(repairOrderId);
        repairOrder.setEstimatedCompletionDate(date);
    }

    /**
     * Searches for a repair order by phone number.
     * 
     * @param phoneNumber Phone number belonging to the customer
     *                    of searched repair order.
     * @return            Either a <code>RepairOrderDTO<code> 
     *                    containing the repair order details or
     *                    null.
     */
    public RepairOrderDTO findRepairOrder(String phoneNumber) {
        return repairOrderRegistry.findRepairOrderByPhone(phoneNumber);
    }

    /**
     * Sets a particular repair order to accepted state. 
     * 
     * @param repairOrderId The ID of the particular repair order.
     */
    public void acceptRepairOrder(int repairOrderId) {
        RepairOrder repairOrder = repairOrderRegistry.findRepairOrderById(repairOrderId);
        repairOrder.acceptRepairOrder(printer);
    }

    /**
     * Sets a particular repair order to rejected state.
     * 
     * @param repairOrderId The ID of the particular repair order.
     */
    public void rejectRepairOrder(int repairOrderId) {
        RepairOrder repairOrder = repairOrderRegistry.findRepairOrderById(repairOrderId);
        repairOrder.rejectRepairOrder();
    }

    /**
     * The specified observer will be notified when a repair order is
     * updated in any way. 
     * 
     * @param obs The observer to notify. 
     */
    public void addRepairOrderObserver(RepairOrderObserver obs) {
        repairOrderObservers.add(obs);
    }
}
