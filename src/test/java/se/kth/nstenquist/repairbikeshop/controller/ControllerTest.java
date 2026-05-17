package se.kth.nstenquist.repairbikeshop.controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;

import se.kth.nstenquist.repairbikeshop.integration.CustomerDTO;
import se.kth.nstenquist.repairbikeshop.integration.CustomerNotFoundException;
import se.kth.nstenquist.repairbikeshop.integration.DatabaseFailureException;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderDTO;
import se.kth.nstenquist.repairbikeshop.integration.RepairOrderRegistry;
import se.kth.nstenquist.repairbikeshop.integration.Printer;
import se.kth.nstenquist.repairbikeshop.integration.RegistryCreator;
import se.kth.nstenquist.repairbikeshop.model.RepairOrderState;

public class ControllerTest {
    private Controller instance;

    @BeforeEach
    void setUp() {
        Printer printer = new Printer();
        RegistryCreator regCreator = new RegistryCreator();
        instance = new Controller(regCreator, printer);
        RepairOrderRegistry.getInstance().clearRegistry();
    }

    @AfterEach
    void tearDown () {
        instance = null;
    }

    @Test
    public void testFindCustomerByPhoneFound() throws CustomerNotFoundException, DatabaseFailureException {
        CustomerDTO result = instance.findCustomerByPhone("123-456 78 90");
        assertNotNull(result, "Existing customer not found");
        assertEquals("Sven Nilsson", result.getName(), 
                     "Wrong customer was returned");
    }

    @Test 
    public void testFindCustomerByPhoneNotFound() {
        assertThrows(CustomerNotFoundException.class, 
                    () -> instance.findCustomerByPhone("non-existing number"),
                    "Searching for non-existing number should throw exception");
    }

    @Test
    public void testDataBaseFailureExceptionThrown() {
        assertThrows(DatabaseFailureException.class,
                    () -> instance.findCustomerByPhone("db-failure"),
                    "Key-identifier <db-failure> should throw exception");
    }

    @Test
    public void testCreateRepairOrderStoredCorrectly() {
        instance.createRepairOrder("broken", "123-456 78 90");
        List<RepairOrderDTO> orders = instance.findAllRepairOrders();
        assertEquals(1, orders.size(), "There should be exactly 1 repair order in registry");
        assertEquals("broken", orders.get(0).getDescription(), "Repair order details not upheld");
    }

    @Test
    public void testFindAllRepairOrdersEmptyList() {
        List<RepairOrderDTO> result = instance.findAllRepairOrders();
        assertTrue(result.isEmpty(), "No created repair orders: List should be empty");
    }

     @Test
    public void testFindAllRepairOrdersOneInstance() {
        instance.createRepairOrder("broken", "123-456 78 90");
        List<RepairOrderDTO> result = instance.findAllRepairOrders();
        assertEquals(1, result.size(), "One created repair order should be returned");
    }

    @Test
    public void testDiagnosticResultSetCorrectly() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO order = instance.findAllRepairOrders().get(0);
        instance.setDiagnosticResult(order.getRepairOrderId(), "very broken indeed");
        RepairOrderDTO updatedOrder = instance.findAllRepairOrders().get(0);
        assertEquals("very broken indeed", updatedOrder.getDiagnosticReportDescr(), 
                    "Diagnostic report was not set correctly");
    }

    @Test
    public void testAddRepairTaskAddedCorrectly() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO order = instance.findAllRepairOrders().get(0);
        instance.addRepairTask("Fix bike", "Needs fixing", 100, order.getRepairOrderId());
        RepairOrderDTO updatedOrder = instance.findAllRepairOrders().get(0);
        assertEquals("Fix bike", updatedOrder.getRepairTasks().get(0).getName(),
                     "Wrong repair task name");
        assertEquals("Needs fixing", updatedOrder.getRepairTasks().get(0).getDescription(),
                     "Wrong repair task description");
        assertEquals(100, updatedOrder.getRepairTasks().get(0).getCost(),
                     "Wrong repair task cost");
    }
    
    @Test
    public void testAddRepairTaskNullParam() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO order = instance.findAllRepairOrders().get(0);
        instance.addRepairTask(null, null, 100, order.getRepairOrderId());
        RepairOrderDTO updatedOrder = instance.findAllRepairOrders().get(0);
        assertNull(updatedOrder.getRepairTasks().get(0).getName(), "Repair task name should be null");
        assertNull(updatedOrder.getRepairTasks().get(0).getDescription(), "Repair task description should be null");
    }
    
    @Test
    public void testEstimatedCompletionDateSetCorrectly() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO order = instance.findAllRepairOrders().get(0);
        instance.setEstimatedCompletionDate("2026-05-04", order.getRepairOrderId());
        RepairOrderDTO updatedOrder = instance.findAllRepairOrders().get(0);
        assertEquals("2026-05-04", updatedOrder.getEstimatedCompletionDate(),
                     "Wrong estimated completion date");
    }

    @Test
    public void testFindRepairOrderFound() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO result = instance.findRepairOrder("123-456 78 90");
        assertNotNull(result, "Existing repair order not found");
        assertEquals("123-456 78 90", result.getCustomer().getPhoneNumber(), "Wrong repair order returned");
    }

    @Test
    public void testFindRepairOrderNotFound() {
        RepairOrderDTO result = instance.findRepairOrder("non-existing number");
        assertNull(result, "Non-existing number should not return a repair order");
    }

    @Test
    public void testAcceptRepairOrderStateChanged() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO order = instance.findAllRepairOrders().get(0);
        RepairOrderState state = order.getState();
        instance.acceptRepairOrder(order.getRepairOrderId());
        RepairOrderDTO updatedOrder = instance.findAllRepairOrders().get(0);
        assertNotEquals(state, updatedOrder.getState(), "Accepted repair order should have new state");
        assertEquals(RepairOrderState.ACCEPTED, updatedOrder.getState(),
                     "Accepted repair order should have accepted state");
    }

    @Test
    public void testRejectRepairOrderStateChanged() {
        instance.createRepairOrder("broken", "123-456 78 90");
        RepairOrderDTO order = instance.findAllRepairOrders().get(0);
        RepairOrderState state = order.getState();
        instance.rejectRepairOrder(order.getRepairOrderId());
        RepairOrderDTO updatedOrder = instance.findAllRepairOrders().get(0);
        assertNotEquals(state, updatedOrder.getState(), "Rejected repair order should have new state");
        assertEquals(RepairOrderState.REJECTED, updatedOrder.getState(),
                     "Rejected repair order should have rejected state");
    }
}
