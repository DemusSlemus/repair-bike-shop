package se.kth.nstenquist.repairbikeshop.integration;

/**
 * Creates and holds references to <code>CustomerRegistry<code>
 * and <code>RepairOrderRegistry<code>
 */
public class RegistryCreator {
    private CustomerRegistry customerRegistry = CustomerRegistry.getInstance();
    private RepairOrderRegistry repairOrderRegistry = RepairOrderRegistry.getInstance();

    /** 
     * Get the value of <code>customerRegistry<code>
     * 
     * @return the value of <code>customerRegistry<code>
     */
    public CustomerRegistry getCustomerRegistry() {
        return customerRegistry;
    }

    /** 
     * Get the value of <code>repairOrderRegistry<code>
     * 
     * @return the value of <code>repairOrderRegistry<code>
     */
    public RepairOrderRegistry getRepairOrderRegistry() {
        return repairOrderRegistry;
    }
}
