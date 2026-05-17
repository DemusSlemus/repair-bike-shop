package se.kth.nstenquist.repairbikeshop.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import se.kth.nstenquist.repairbikeshop.model.RepairOrder;
import se.kth.nstenquist.repairbikeshop.model.Bike;
import se.kth.nstenquist.repairbikeshop.model.Customer;

public class RepairOrderDTOTest {

    @Test
    public void testToString() {
        String bikeBrand = "ABC";
        String bikeModel = "Model-1";
        String bikeSerialNo = "12345";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        String description = "Bike broken";
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, false, 0);
        RepairOrder repairOrder = new RepairOrder(description, customer);
        RepairOrderDTO instance = new RepairOrderDTO(repairOrder);
        String expResult = "ID: " + repairOrder.getRepairOrderId() + ", \n" +
                            "Creation date: " + repairOrder.getCreationDate() + ", \n" +
                            "State: " + repairOrder.getState() + ", \n" +
                            "Customer name: " + name + ", \n" +
                            "Customer phone: " + phoneNumber + ", \n" + 
                            "Customer email: " + email + ", \n" +
                            "Bike brand: " + bikeBrand + ", \n" + 
                            "Bike model: " + bikeModel + ", \n" + 
                            "Bike serial no: " + bikeSerialNo + ", \n" + 
                            "Customer description: " + description + ", \n" + 
                            "Diagnostic report: " + "Not available" + ", \n" +
                            "Diagnostic date: " + "Not available" + ", \n" +
                            "Total cost: " + repairOrder.getFinalCost() + ", \n" + 
                            "Estimated completion date: " + "Not available";
        String result = instance.toString();
        assertEquals(expResult, result, "Two RepairOrderDTO instances with same states are not equal");
    }
}
