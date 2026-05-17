package se.kth.nstenquist.repairbikeshop.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import se.kth.nstenquist.repairbikeshop.integration.Printer;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;

/**
 * Represents the repair order for a particular customer.
 */
public class RepairOrder {
    private static int nextId = 1;
    private final int repairOrderId;
    private String creationDate;
    private RepairOrderState state;
    private Customer customer;
    private String description;
    private DiagnosticReport diagnosticReport;
    private List<RepairTask> repairTasks;
    private double totalCost;
    private String estimatedCompletionDate;
    private List<RepairOrderObserver> repairOrderObservers = new ArrayList<>();
    private DiscountStrategy discountStrategy;

    /**
     * Creates a new instance.
     * 
     * @param description The description from the customer.
     * @param customer    The representation of the customer.
     */
    public RepairOrder(String description, Customer customer) {
        this.repairOrderId = nextId;
        nextId++;
        this.creationDate = LocalDateTime.now().toString();
        this.state = RepairOrderState.NEWLY_CREATED;
        this.customer = customer;
        this.description = description;
        this.diagnosticReport = null;
        this.repairTasks = new ArrayList<>();
        this.totalCost = 0;
        this.estimatedCompletionDate = null;
        if (customer.getMember()) {
            discountStrategy = new MemberDiscountStrategy();
        }
        else {
            discountStrategy = new NoDiscountStrategy();
        }
    }

    /**
     * Sets the diagnostic report of the repair order. 
     * 
     * @param diagnosticReportDescr The diagnostic description from
     *                              the technician. 
     */
    public void setDiagnosticResult(String diagnosticReportDescr) {
        this.diagnosticReport = new DiagnosticReport(diagnosticReportDescr);
        updateStateIfReadyForApproval();
        notifyObservers();
    }

    /**
     * Adds a new repair task to the repair order.
     * 
     * @param name        The name of the repair task.
     * @param description The description of the repair task.
     * @param cost        The cost of the repair task.
     */
    public void addRepairTask(String name, String description, double cost) {
        repairTasks.add(new RepairTask(name, description, cost));
        totalCost += cost;
        updateStateIfReadyForApproval();
        notifyObservers();
    }

    /**
     * Sets the estimated completion date for the repair order.
     * 
     * @param date The estimated completion date.
     */
    public void setEstimatedCompletionDate(String date) {
        estimatedCompletionDate = date;
        notifyObservers();
    }

    /**
     * Updates the repair order to accepted state and sends 
     * information to printer.
     * 
     * @param printer Reference to the printer interface.
     */
    public void acceptRepairOrder(Printer printer) {
        state = RepairOrderState.ACCEPTED;
        printer.printRepairOrder(new RepairOrderDTO(this));
        notifyObservers();
    }

    /**
     * Updates the repair order to rejected state.
     */
    public void rejectRepairOrder() {
        state = RepairOrderState.REJECTED;
        notifyObservers();
    }

    /**
     * Updates the repair orders state if there is a diagnostic 
     * report and atleast one repair task. 
     */
    private void updateStateIfReadyForApproval() {
        if (diagnosticReport != null && !repairTasks.isEmpty()) {
            state = RepairOrderState.READY_FOR_APPROVAL;
        }
    }

    private void notifyObservers() {
        for (RepairOrderObserver obs : repairOrderObservers) {
            obs.updatedRepairOrder(new RepairOrderDTO(this));
        }
    }

    /**
     * The specified observer will be notified when this repair order
     * is updated in any way. 
     * 
     * @param obs The observer to notify.
     */
    public void addRepairOrderObserver(RepairOrderObserver observer) {
        repairOrderObservers.add(observer);
    }

    /**
     * The specified observers will be notified when this repair order
     * is updated in any way.
     * 
     * @param observers The observers to notify. 
     */
    public void addRepairOrderObservers(List<RepairOrderObserver> observers) {
        repairOrderObservers.addAll(observers);
        notifyObservers();
    }

    /** 
     * Get the value of <code>repairOrderId<code>
     * 
     * @return the value of <code>repairOrderId<code>
     */
    public int getRepairOrderId() {
        return repairOrderId;
    }

    /** 
     * Get the value of <code>creationDate<code>
     * 
     * @return the value of <code>creationDate<code>
     */
    public String getCreationDate() {
        return creationDate;
    }

    /** 
     * Get the value of <code>state<code>
     * 
     * @return the value of <code>state<code>
     */
    public RepairOrderState getState() {
        return state;
    }

    /** 
     * Get the value of <code>customer<code>
     * 
     * @return the value of <code>customer<code>
     */
    public Customer getCustomer() {
        return customer;
    }

    /** 
     * Get the value of <code>description<code>
     * 
     * @return the value of <code>description<code>
     */
    public String getDescription() {
        return description;
    }

    /** 
     * Get the value of <code>diagnosticReport<code>
     * 
     * @return the value of <code>diagnosticReport<code>
     */
    public DiagnosticReport getDiagnosticReport() {
        return diagnosticReport;
    }

    /** 
     * Get the value of <code>repairTasks<code>
     * 
     * @return the value of <code>repairTasks<code>
     */
    public List<RepairTask> getRepairTasks() {
        return repairTasks;
    }

    /** 
     * Get the value of <code>totalCost<code>
     * 
     * @return the value of <code>totalCost<code>
     */
    public double getFinalCost() {
        return discountStrategy.addDiscount(totalCost, customer);
    }

    /** 
     * Get the value of <code>estimatedCompletionDate<code>
     * 
     * @return the value of <code>estimatedCompletionDate<code>
     */
    public String getEstimatedCompletionDate() {
        return estimatedCompletionDate;
    }
}
