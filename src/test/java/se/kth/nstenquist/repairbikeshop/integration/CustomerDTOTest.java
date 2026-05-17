package se.kth.nstenquist.repairbikeshop.integration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import se.kth.nstenquist.repairbikeshop.model.Customer;
import se.kth.nstenquist.repairbikeshop.model.Bike;

public class CustomerDTOTest {

    @Test
    public void testToString() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        String expResult = "Phone number: " + phoneNumber + ", \n" +
                            "Name: " + name + ", \n" +
                            "Email: " + email + ", \n" +
                            "Bike brand: " + bikeBrand + ", \n" +
                            "Bike model: " + bikeModel + ", \n" +
                            "Bike serial number: " + bikeSerialNo;
        String result = instance.toString();
        assertEquals(expResult, result, "Wrong string returned by toString");
    }

    @Test
    public void testToStringNullParam() {
        String bikeBrand = null;
        String bikeModel = null;
        String bikeSerialNo = null;
        String phoneNumber = null;
        String name = null;
        String email = null;
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        String expResult = "Phone number: " + phoneNumber + ", \n" +
                            "Name: " + name + ", \n" +
                            "Email: " + email + ", \n" +
                            "Bike brand: " + bikeBrand + ", \n" +
                            "Bike model: " + bikeModel + ", \n" +
                            "Bike serial number: " + bikeSerialNo;
        String result = instance.toString();
        assertEquals(expResult, result, "Wrong string returned by toString");
    }

    @Test
    public void testToStringEmptyStringParam() {
        String bikeBrand = "";
        String bikeModel = "";
        String bikeSerialNo = "";
        String phoneNumber = "";
        String name = "";
        String email = "";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        String expResult = "Phone number: " + phoneNumber + ", \n" +
                            "Name: " + name + ", \n" +
                            "Email: " + email + ", \n" +
                            "Bike brand: " + bikeBrand + ", \n" +
                            "Bike model: " + bikeModel + ", \n" +
                            "Bike serial number: " + bikeSerialNo;
        String result = instance.toString();
        assertEquals(expResult, result, "Wrong string returned by toString");
    }

    @Test
    public void testEquals() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(customer);
        boolean expResult = true;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with same states are not equal");
    }

    @Test
    public void testEqualsBikeBrand() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike("Biltema", bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, name, email, anotherBike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different bike brands are equal");
    }

    @Test
    public void testEqualsBikeModel() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike(bikeBrand, "SuperBike1000", bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, name, email, anotherBike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different bike models are equal");
    }

    @Test
    public void testEqualsBikeSerialNo() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Bike anotherBike = new Bike(bikeBrand, bikeModel, "11111");
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, name, email, anotherBike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different bike serial no. are equal");
    }

    @Test
    public void testEqualsPhoneNumber() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer("999-999", name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different phone numbers are equal");
    }

    @Test
    public void testEqualsName() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, "Olof", email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different names are equal");
    }

    @Test
    public void testEqualsEmail() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, name, "svennis@gmail.com", bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different emails are equal");
    }

    @Test
    public void testEqualsNullParam() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, name, null, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different emails are equal");
    }

    @Test
    public void testEqualsEmptyStringParam() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        Customer anotherCustomer = new Customer(phoneNumber, name, "", bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        CustomerDTO anotherInstance = new CustomerDTO(anotherCustomer);
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "Two CustomerDTO instances with different emails are equal");
    }

    @Test
    public void testEqualsToJavaLangObject() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        Object anotherInstance = new Object();
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "CustomerDTO instance equal to instance of java.lang.Object");
    }

    @Test
    public void testEqualsNull() {
        String bikeBrand = "Merida";
        String bikeModel = "Big-Nine 400";
        String bikeSerialNo = "45568";
        String phoneNumber = "123-456";
        String name = "Sven";
        String email = "s@gmail.com";
        boolean member = false;
        int completedRepairOrders = 0;
        Bike bike = new Bike(bikeBrand, bikeModel, bikeSerialNo);
        Customer customer = new Customer(phoneNumber, name, email, bike, member, completedRepairOrders);
        CustomerDTO instance = new CustomerDTO(customer);
        Object anotherInstance = null;
        boolean expResult = false;
        boolean result = instance.equals(anotherInstance);
        assertEquals(expResult, result, "CustomerDTO instance equal to null");
    }
}
