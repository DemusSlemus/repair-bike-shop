package se.kth.nstenquist.repairbikeshop.integration;

import java.util.ArrayList;
import java.util.List;
import se.kth.nstenquist.repairbikeshop.model.RepairOrder;
import se.kth.nstenquist.repairbikeshop.model.Customer;

/**
 * Contains all calls to the data store with repair orders. 
 * This class is a singleton.
 */
public class RepairOrderRegistry {
    private static final RepairOrderRegistry INSTANCE = 
        new RepairOrderRegistry(); 
    private List<RepairOrder> repairOrders = new ArrayList<>();

    private RepairOrderRegistry() {
    }

    /**
     * @return the singleton instance of the repair order registry.
     */
    public static RepairOrderRegistry getInstance() {
        return INSTANCE;
    }

    public void clearRegistry() {
        repairOrders.clear();
    }

    /**
     * Stores a particular repair order in the list of repair orders. 
     * 
     * @param repairOrder The repair order to be stored. 
     */
    public void storeRepairOrder(RepairOrder repairOrder) {
        repairOrders.add(repairOrder);
    }

    /**
     * Returns all the repair orders in the registry as a list
     * of DTOs.
     * 
     * @return The list of repair orders.
     */
    public List<RepairOrderDTO> findAllRepairOrders() {
        List<RepairOrderDTO> repairOrderDTOs = new ArrayList<>();
        for (RepairOrder repairOrder : repairOrders) {
            repairOrderDTOs.add(new RepairOrderDTO(repairOrder));
        }
        return repairOrderDTOs;
    }

    /**
     * Searches the list of repair orders by ID and returns a
     * <code>repairOrder<code> if one matches the ID.
     * 
     * @param repairOrderId The searched ID.
     * @return              Either a <code>repairOrder> or null.
     */
    public RepairOrder findRepairOrderById(int repairOrderId) {
        for (RepairOrder repairOrder : repairOrders) {
            if (repairOrder.getRepairOrderId() == repairOrderId) {
                return repairOrder;
            }
        }
        return null;
    }

    /**
     * Searches the list of repair orders by phone number and
     * returns a <code>repairOrderDTO<code> of the repair order 
     * matching the phone number.
     * 
     * @param phoneNumber The searched phone number.
     * @return            Either a <code>repairOrderDTO<code>
     *                    or null.
     */
    public RepairOrderDTO findRepairOrderByPhone(String phoneNumber) {
        for (RepairOrder repairOrder : repairOrders) {
            Customer customer = repairOrder.getCustomer();
            if (customer.getPhoneNumber().equals(phoneNumber)) {
                return new RepairOrderDTO(repairOrder);
            }
        }
        return null;
    }
}
