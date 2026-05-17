package se.kth.nstenquist.repairbikeshop.view;

import se.kth.nstenquist.repairbikeshop.model.RepairOrderObserver;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;

/**
 * This class prints repair orders to <code>System.out<code> when a
 * repair order has been updated in anyway. 
 */
public class RepairOrderView implements RepairOrderObserver {
    
    @Override
    public void updatedRepairOrder(RepairOrderDTO updatedRepairOrder) {
        printUpdatedRepairOrder(updatedRepairOrder);
    }

    private void printUpdatedRepairOrder(RepairOrderDTO updatedRepairOrder) {
        System.out.println("### A repair order has been updated ###");
        System.out.println("============================================");
        System.out.println(updatedRepairOrder);
        System.out.println("============================================\n");
    }
}
