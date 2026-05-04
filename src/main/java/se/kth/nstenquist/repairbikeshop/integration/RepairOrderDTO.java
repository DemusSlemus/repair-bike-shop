package se.kth.nstenquist.repairbikeshop.integration;

import java.util.ArrayList;
import java.util.List;

import se.kth.nstenquist.repairbikeshop.model.DiagnosticReport;
import se.kth.nstenquist.repairbikeshop.model.RepairOrderState;
import se.kth.nstenquist.repairbikeshop.model.RepairTask;
import se.kth.nstenquist.repairbikeshop.model.RepairOrder;

/**
 * Contains information about a single repair order instance, immutable.
 */
public class RepairOrderDTO {
    private final int repairOrderId;
    private final String creationDate;
    private final RepairOrderState state;
    private final CustomerDTO customer;
    private final String description;
    private final String diagnosticReportDescr;
    private final String diagnosticDate;
    private final List<RepairTaskDTO> repairTasks;
    private final double totalCost;
    private final String estimatedCompletionDate;

    /**
     * Creates a new instance representing information about a
     * particular repair order. 
     * 
     * @param repairOrder The particular repair order representation.
     */
    public RepairOrderDTO(RepairOrder repairOrder) {
        this.repairOrderId = repairOrder.getRepairOrderId();
        this.creationDate = repairOrder.getCreationDate();
        this.state = repairOrder.getState();
        this.customer = new CustomerDTO(repairOrder.getCustomer());
        this.description = repairOrder.getDescription();

        DiagnosticReport diagnosticReport = repairOrder.getDiagnosticReport();
        if (diagnosticReport != null) {
            this.diagnosticReportDescr = diagnosticReport.getDescription();
            this.diagnosticDate = diagnosticReport.getDate();
        }
        else {
            this.diagnosticReportDescr = null;
            this.diagnosticDate = null;
        }

        this.repairTasks = new ArrayList<>();
        for (RepairTask task : repairOrder.getRepairTasks()) {
            this.repairTasks.add(new RepairTaskDTO(task));
        }

        this.totalCost = repairOrder.getTotalCost();
        this.estimatedCompletionDate = repairOrder.getEstimatedCompletionDate();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("ID: " + repairOrderId + ", \n");
        builder.append("Creation date: " + creationDate + ", \n");
        builder.append("State: " + state + ", \n");
        builder.append("Customer name: " + customer.getName() + ", \n");
        builder.append("Customer phone: " + customer.getPhoneNumber() + ", \n");
        builder.append("Customer email: " + customer.getEmail() + ", \n");
        BikeDTO bike = customer.getBike();
        builder.append("Bike brand: " + bike.getBikeBrand() + ", \n");
        builder.append("Bike model: " + bike.getBikeModel() + ", \n");
        builder.append("Bike serial no: " + bike.getBikeSerialNo() + ", \n");
        builder.append("Customer description: " + description + ", \n");
        builder.append("Diagnostic report: ")
               .append(diagnosticReportDescr != null
               ? diagnosticReportDescr
               : "Not available")
               .append(", \n");
        builder.append("Diagnostic date: ")
               .append(diagnosticDate != null
               ? diagnosticDate
               : "Not available")
               .append(", \n");
        int i = 1;
        for (RepairTaskDTO repairTask : repairTasks) {
            builder.append("Repair Task " + i++ + ":\n");
            builder.append("  Name: " + repairTask.getName() + ", \n");
            builder.append("  Description: " + repairTask.getDescription() + ", \n");
            builder.append("  Cost: " + repairTask.getCost() + ", \n");
        }
        builder.append("Total cost: " + totalCost + ", \n");
        builder.append("Estimated completion date: ")
               .append(estimatedCompletionDate != null
               ? estimatedCompletionDate
               : "Not available")
               .append("\n");
        return builder.toString();
    }

    /**
     * Returns the repair order ID.
     * 
     * @return The repair order ID.
     */
    public int getRepairOrderId() {
        return repairOrderId;
    }

    /**
     * Returns the repair order state.
     * 
     * @return The repair order state.
     */
    public RepairOrderState getState() {
        return state;
    }

    /**
     * Returns the customers information.
     * 
     * @return The value of <code>customer<code>.
     */
    public CustomerDTO getCustomer() {
        return customer;
    }

    /**
     * Returns the customers problem description.
     * 
     * @return The customers description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the diagnostic report description.
     * 
     * @return The diagnostic report description.
     */
    public String getDiagnosticReportDescr() {
        return diagnosticReportDescr;
    }

    /**
     * Returns the list of repair tasks.
     * 
     * @return The list of repair tasks.
     */
    public List<RepairTaskDTO> getRepairTasks() {
        return repairTasks;
    }

    /**
     * Returns the estimated completion date.
     * 
     * @return The estimated completion date.
     */
    public String getEstimatedCompletionDate() {
        return estimatedCompletionDate;
    }
}
