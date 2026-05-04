package se.kth.nstenquist.repairbikeshop.integration;

import se.kth.nstenquist.repairbikeshop.model.RepairTask;

/**
 * Contains information about a single repair task instance, immutable.
 */
public class RepairTaskDTO {
    private final String name;
    private final String description;
    private final double cost;

    /**
     * Creates a new instance representing information about a particular 
     * repair task.
     * 
     * @param repairTask 
     */
    public RepairTaskDTO(RepairTask repairTask) {
        this.name = repairTask.getName();
        this.description = repairTask.getDescription();
        this.cost = repairTask.getCost();
    }

    /**
     * Returns the name of the repair task.
     * 
     * @return The value of <code>name<code>
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the description of the repair task.
     * 
     * @return The value of <code>description<code>
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the cost of the repair task.
     * 
     * @return The value of <code>cost<code>
     */
    public double getCost() {
        return cost;
    }
}
