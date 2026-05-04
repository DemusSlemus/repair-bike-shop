package se.kth.nstenquist.repairbikeshop.model;

/**
 * Represents a particular customer.
 */
public class Customer {
    private String phoneNumber;
    private String name;
    private String email;
    private Bike bike;

    /**
     * Creates a new instance.
     * 
     * @param phoneNumber The customers phone number.
     * @param name        The customers name.  
     * @param email       The customers email.
     * @param bike        The customers bike. 
     */
    public Customer(String phoneNumber, String name, String email, Bike bike) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.email = email;
        this.bike = bike;
    }

    /** 
     * Get the value of <code>phoneNumber<code>
     * 
     * @return the value of <code>phoneNumber<code>
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /** 
     * Get the value of <code>name<code>
     * 
     * @return the value of <code>name<code>
     */
    public String getName() {
        return name;
    }

    /** 
     * Get the value of <code>email<code>
     * 
     * @return the value of <code>email<code>
     */
    public String getEmail() {
        return email;
    }

    /** 
     * Get the value of <code>bike<code>
     * 
     * @return the value of <code>bike<code>
     */
    public Bike getBike() {
        return bike;
    }
}
