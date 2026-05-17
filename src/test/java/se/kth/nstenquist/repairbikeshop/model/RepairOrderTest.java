package se.kth.nstenquist.repairbikeshop.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;
import java.util.ArrayList;
import se.kth.nstenquist.repairbikeshop.integration.Printer;

public class RepairOrderTest {
    private RepairOrder instance;

    @BeforeEach
    void setUp() {
        Bike bike = new Bike("Merida", "Big-Nine 400", "123");
        Customer customer = new Customer("123-456", "Sven", "sven@gmail.com", bike,
                                        false, 0);
        instance = new RepairOrder("Bike broken", customer);
    }

    @AfterEach
    void tearDown() {
        instance = null;
    }

    @Test
    public void testRepairOrderUniqueID() {
        Bike bike = new Bike("Merida", "Big-Nine 7000", "789");
        Customer customer = new Customer("111-222", "Jan", "jan@gmail.com", bike,
                                        false, 0);
        RepairOrder anotherInstance = new RepairOrder("Bike also broken", customer);
        int firstId = instance.getRepairOrderId();
        int secondId = anotherInstance.getRepairOrderId();
        assertNotEquals(firstId, secondId, "The IDs are not unique");
    }

    @Test
    public void testRepairOrderCorrectInitialState() {
        RepairOrderState expResult = RepairOrderState.NEWLY_CREATED;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "The initial state should be NEWLY_CREATED");
    }

    @Test
    public void testRepairOrderRepairTaskListIsEmpty() {
        List<RepairTask> expResult = new ArrayList<>();
        List<RepairTask> result = instance.getRepairTasks();
        assertEquals(expResult, result, "The repair task array should initially be empty");
    }

    @Test 
    public void testRepairOrderDiagnosticReportIsNull() {
        DiagnosticReport result = instance.getDiagnosticReport();
        assertNull(result,"The diagnostic report should initially be null");
    }

    @Test
    public void testSetDiagnosticResultStoredCorrectly() {
        String description = "broken";
        instance.setDiagnosticResult(description);
        String result = instance.getDiagnosticReport().getDescription();
        assertEquals(description, result, "The diagnostic report was not stored correctly");
    }

    @Test
    public void testSetDiagnosticResultStateNotChanged() {
        instance.setDiagnosticResult("broken");
        RepairOrderState expResult = RepairOrderState.NEWLY_CREATED;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "State should not have been changed");
    }

    @Test
    public void testSetDiagnosticResultStateChanged() {
        instance.addRepairTask("Needs tires", "No tires is bad", 500);
        instance.setDiagnosticResult("broken");
        RepairOrderState expResult = RepairOrderState.READY_FOR_APPROVAL;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "State should have been changed");
    }

    @Test
    public void testAddRepairTaskAddedCorrectly() {
        instance.addRepairTask("Needs tires", "No tires is bad", 0);
        List<RepairTask> repairTasks = instance.getRepairTasks();
        RepairTask repairTask = repairTasks.get(0);
        String expResult = "Needs tires";
        String result = repairTask.getName();
        assertEquals(expResult, result, "The repair task is not stored correctly");
    }

    @Test
    public void testAddRepairTaskCostUpdatedCorrectly() {
        double expResult = 100;
        instance.addRepairTask("Needs tires", "No tires is bad", expResult);
        double result = instance.getFinalCost();
        assertEquals(expResult, result, "The cost was not updated correctly");
    }

    @Test
    public void testAddRepairTaskStateNotChanged() {
        instance.addRepairTask("Needs tires", "No tires is bad", 0);
        RepairOrderState expResult = RepairOrderState.NEWLY_CREATED;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "The state should not have been changed");
    }

    @Test
    public void testAddRepairTaskStateChanged() {
        instance.setDiagnosticResult("broken");
        instance.addRepairTask("task", "desc", 10);
        RepairOrderState expResult = RepairOrderState.READY_FOR_APPROVAL;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "State should have been changed");
    }

    @Test
    public void testSetEstimatedCompletionDateStoredCorrectly() {
        String date = "2025-06-01";
        instance.setEstimatedCompletionDate(date);
        String result = instance.getEstimatedCompletionDate();
        assertEquals(date, result, "Estimated completion date not set correctly");
    }

    @Test
    public void testAcceptRepairOrderStateChanged() {
        Printer printer = new Printer();
        instance.acceptRepairOrder(printer);
        RepairOrderState expResult = RepairOrderState.ACCEPTED;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "The state should have changed");
    }

    @Test
    public void testRejectRepairOrderStateChanged() {
        instance.rejectRepairOrder();
        RepairOrderState expResult = RepairOrderState.REJECTED;
        RepairOrderState result = instance.getState();
        assertEquals(expResult, result, "The state should have changed");
    }
}
