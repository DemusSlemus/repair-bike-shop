package se.kth.nstenquist.repairbikeshop.model;

/**
 * Represents a particular repair task for the customers bike.
 */
public class RepairTask {
    private String name;
    private String description;
    private double cost;

    /**
     * Creates a new instance.
     * 
     * @param name        The name of the repair task.
     * @param description The description of the repair task.
     * @param cost        The cost of the repair task.
     */
    public RepairTask(String name, String description, double cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    /** 
     * Get the value of <code>name<code>
     * 
     * @return the value of <code>name<code>
     */
    public String getName() {
        return name;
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
     * Get the value of <code>cost<code>
     * 
     * @return the value of <code>cost<code>
     */
    public double getCost() {
        return cost;
    }
}
