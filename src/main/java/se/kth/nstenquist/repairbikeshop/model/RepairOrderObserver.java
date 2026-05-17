package se.kth.nstenquist.repairbikeshop.model;

import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;

/**
 * An observing interface for receiving notifications about changes to repair 
 * orders. Any class interested in receiving such notifications implements
 * the interface. 
 */
public interface RepairOrderObserver {

    /**
     * Invoked when a repair order is updated in any way.
     * 
     * @param repairOrderDTO The updated repair order. 
     */
    void updatedRepairOrder(RepairOrderDTO updatedRepairOrder);
}
