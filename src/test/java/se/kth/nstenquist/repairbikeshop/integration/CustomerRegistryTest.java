package se.kth.nstenquist.repairbikeshop.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import se.kth.nstenquist.repairbikeshop.model.Customer;
import se.kth.nstenquist.repairbikeshop.model.Bike;

public class CustomerRegistryTest {
    private CustomerRegistry instance;

    @BeforeEach
    void setUp() {
        instance = CustomerRegistry.getInstance();
        instance.clearRegistry();
    }

    @AfterEach
    void tearDown() {
        instance = null;
    }

    @Test
    public void testFindCustomerByPhoneDTOFound() throws CustomerNotFoundException, DatabaseFailureException {
        Bike searchedCustomerBike = new Bike("Merida", "Big-Nine 400", "12345");
        Customer searchedCustomer = new Customer("123-456 78 90", "Sven Nilsson",
                                                 "snils@gmail.com", searchedCustomerBike,
                                                  false, 0);
        CustomerDTO searchedCustomerDTO = new CustomerDTO(searchedCustomer);
        CustomerDTO expResult = searchedCustomerDTO;
        CustomerDTO result = instance.findCustomerByPhoneDTO("123-456 78 90");
        assertEquals(expResult, result, "Existing customer was not found");
    }

    @Test
    public void testFindCustomerByPhoneDTONotFound() {
        assertThrows(CustomerNotFoundException.class, 
                    () -> instance.findCustomerByPhoneDTO("non-existing number"), 
                    "Searching for a non-existing number should throw exception");
    }

    @Test
    public void testDataBaseFailureExceptionThrown() {
        assertThrows(DatabaseFailureException.class,
                    () -> instance.findCustomerByPhoneDTO("db-failure"),
                    "Key-identifier <db-failure> should throw exception");
    }

    @Test
    public void testExceptionContainsPhoneNumber() {
        CustomerNotFoundException exc = assertThrows(CustomerNotFoundException.class,
                                        () -> instance.findCustomerByPhoneDTO("non-existing number"));
        assertTrue(exc.getMessage().contains("non-existing number"), "Thrown exception contains the wrong number");
    }

    @Test
    public void testFindCustomerByPhoneFound() {
        Customer result = instance.findCustomerByPhone("123-456 78 90");
        Bike bike = result.getBike();
        assertNotNull(result, "Existing phone number returns null");
        assertEquals("Sven Nilsson", result.getName(), "Existing phone number returns wrong customer");
        assertEquals("snils@gmail.com", result.getEmail(), "Existing phone number returns wrong customer");
        assertEquals("Merida", bike.getBikeBrand(), "Existing phone number returns wrong customer");
        assertEquals("Big-Nine 400", bike.getBikeModel(), "Existing phone number returns wrong customer");
        assertEquals("12345", bike.getBikeSerialNo(), "Existing phone number returns wrong customer");
    }

    @Test
    public void testFindCustomerByPhoneNotFound() {
        Customer result = instance.findCustomerByPhone("non-existing number");
        assertNull(result, "A non-existing customer should return null");
    }
}
