package se.kth.nstenquist.repairbikeshop.model;

/**
 * Represents a particular customer.
 */
public class Customer {
    private String phoneNumber;
    private String name;
    private String email;
    private Bike bike;
    private boolean member;
    private int completedRepairOrders;

    /**
     * Creates a new instance.
     * 
     * @param phoneNumber The customers phone number.
     * @param name        The customers name.  
     * @param email       The customers email.
     * @param bike        The customers bike. 
     */
    public Customer(String phoneNumber, String name, String email, Bike bike,
                    boolean member, int completedRepairOrders) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.email = email;
        this.bike = bike;
        this.member = member;
        this.completedRepairOrders = completedRepairOrders;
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

    /**
     * Get the value of <code>member<code>
     * 
     * @return the value of <code>member<code>
     */
    public boolean getMember() {
        return member;
    }

    /**
     * Get the value of <code>completedRepairOrders<code>
     * 
     * @return the value of <code>completedRepairOrders<code>
     */
    public int getCompletedRepairOrders() {
        return completedRepairOrders;
    }
}
