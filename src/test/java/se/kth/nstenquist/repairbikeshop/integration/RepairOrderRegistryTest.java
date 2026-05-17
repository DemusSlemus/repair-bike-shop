package se.kth.nstenquist.repairbikeshop.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import se.kth.nstenquist.repairbikeshop.model.RepairOrder;
import se.kth.nstenquist.repairbikeshop.model.Customer;
import se.kth.nstenquist.repairbikeshop.model.Bike;

public class RepairOrderRegistryTest {
    private RepairOrderRegistry instance;

    @BeforeEach
    void setUp() {
        instance = RepairOrderRegistry.getInstance();
        instance.clearRegistry();
    }

    @AfterEach
    void tearDown() {
        instance = null;
    }

    private RepairOrder createRepairOrder() {
        Bike bike = new Bike("Merida", "Big-Nine 400", "12345");
        Customer customer = new Customer("123-456", "Sven", "s@gmail.com", bike,
                                        false, 0);
        RepairOrder order = new RepairOrder("Bike broken", customer);
        instance.storeRepairOrder(order);
        return order;
    }

    @Test
    public void testStoreRepairOrderStoredCorrectly() {
        RepairOrder order = createRepairOrder();
        RepairOrder result = instance.findRepairOrderById(order.getRepairOrderId());
        assertEquals(order, result, "Retrieved repair order should be equal to stored repair order");
    }

    @Test
    public void testFindAllRepairOrdersEmptyRegistry() {
        List<RepairOrderDTO> result = instance.findAllRepairOrders();
        assertTrue(result.isEmpty(), "The repair order registry should be empty");
    }

    @Test
    public void testFindAllRepairOrdersOneInstance() {
        createRepairOrder();
        List<RepairOrderDTO> result = instance.findAllRepairOrders();
        assertEquals(1, result.size(), "The repair order registry should contain 1 repair order");
    }

    @Test
    public void testFindAllRepairOrdersMultipleInstances() {
        createRepairOrder();
        createRepairOrder();
        List<RepairOrderDTO> result = instance.findAllRepairOrders();
        assertEquals(2, result.size(), "The repair order registry should contain 2 repair orders");
    }

    @Test
    public void testFindRepairOrderByIdFound() {
        RepairOrder order = createRepairOrder();
        RepairOrder result = instance.findRepairOrderById(order.getRepairOrderId());
        assertEquals(order, result, "Repair order with known ID not found");
    }

    @Test
    public void testFindRepairOrderByIdNotFound() {
        createRepairOrder();
        RepairOrder result = instance.findRepairOrderById(999);
        assertNull(result, "Non-existing ID returns repair order");
    }

    @Test
    public void testFindRepairOrderByPhoneFound() {
        createRepairOrder();
        RepairOrderDTO result = instance.findRepairOrderByPhone("123-456");
        assertNotNull(result, "RepairOrder with known phone number not found");
        assertEquals("123-456", result.getCustomer().getPhoneNumber(), "Incorrect repair order returned");
    }

    @Test
    public void testFindRepairOrderByPhoneNotFound() {
        createRepairOrder();
        RepairOrderDTO result = instance.findRepairOrderByPhone("non-existing number");
        assertNull(result, "Non-existing number returned a repair order");
    }

    @Test
    public void testFindRepairOrderByPhoneCorrectOrderReturned() {
        RepairOrder order = createRepairOrder();
        Customer customer = new Customer("999-999", "Jan", "j@gmail.com", order.getCustomer().getBike(),
                                        false, 0);
        RepairOrder anotherOrder = new RepairOrder("Bike broken", customer);
        instance.storeRepairOrder(anotherOrder);
        RepairOrderDTO result = instance.findRepairOrderByPhone("123-456");
        assertEquals("123-456", result.getCustomer().getPhoneNumber());
    }
}
