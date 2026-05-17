package se.kth.nstenquist.repairbikeshop.integration;

import java.util.ArrayList;
import java.util.List;
import se.kth.nstenquist.repairbikeshop.model.Customer;
import se.kth.nstenquist.repairbikeshop.model.Bike;

/**
 * Contains all calls to the data store with registered customers. 
 * This class is a singleton.
 */
public class CustomerRegistry {
    private static final CustomerRegistry INSTANCE = new CustomerRegistry();
    private List<Customer> customers = new ArrayList<>();
    
    private CustomerRegistry() {
        addCustomers();
    }

    /**
     * @return the singleton instance of the customer registry.
     */
    public static CustomerRegistry getInstance() {
        return INSTANCE;
    }

    void clearRegistry() {
        customers.clear();
        addCustomers();
    }

    /**
     * Searches the customer list by phone number and returns a 
     * <code>CustomerDTO<code> if a customer was found. 
     * 
     * @param phoneNumber The searched phone number.
     * @return            Either a <code>CustomerDTO<code>
     *                    from the found customer or null. 
     */
    public CustomerDTO findCustomerByPhoneDTO(String phoneNumber) 
        throws CustomerNotFoundException, DatabaseFailureException {

        if (phoneNumber.equals("db-failure")) {
            throw new DatabaseFailureException("Could not connect to customer database.");
        }
        
        for (Customer customer : customers) {
            if (customer.getPhoneNumber().equals(phoneNumber)) {
                return new CustomerDTO(customer);
            }
        }
        throw new CustomerNotFoundException(phoneNumber);
    }

    /**
     * Searches the customer list by phone number and returns a
     * <code>Customer<code> if a customer was found.
     * 
     * @param phoneNumber The searched phone number.
     * @return            Either a <code>Customer<code>
     *                    or null. 
     */
    public Customer findCustomerByPhone(String phoneNumber) {
        for (Customer customer : customers) {
            if (customer.getPhoneNumber().equals(phoneNumber)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Adds customer instances to the list of customers in the class. 
     * This replaces a customer database.
     */
    private void addCustomers() {

        Bike bike1 = new Bike("Merida", "Big-Nine 400", "12345");
        Customer customer1 = new Customer("123-456 78 90", "Sven Nilsson", 
                                        "snils@gmail.com", bike1,
                                        false, 0);
        customers.add(customer1);

        Bike bike2 = new Bike("Merida", "Big-Nine 7000", "12455");
        Customer customer2 = new Customer("123-455 77 99", "Tage Olofsson", 
                                        "tolof@hotmail.com", bike2,
                                        true, 0);
        customers.add(customer2);

        Bike bike3 = new Bike("Trek", "Domane", "541122");
        Customer customer3 = new Customer("123-000 13 37", "Marie Andersson", 
                                        "mande@gmail.com", bike3,
                                        true, 5);
        customers.add(customer3);
    }
}
