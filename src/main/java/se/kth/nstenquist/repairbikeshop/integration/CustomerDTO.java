package se.kth.nstenquist.repairbikeshop.integration;

import java.util.Objects;
import se.kth.nstenquist.repairbikeshop.model.Customer;

/**
 * Contains information about a single customer instance, immutable.
 */
public class CustomerDTO {
    private final String phoneNumber;
    private final String name;
    private final String email;
    private final BikeDTO bike;

    /**
     * Creates a new instance representing information about a 
     * particular customer
     * 
     * @param customer The particular customer represenation.
     */
    public CustomerDTO(Customer customer) {
        this.phoneNumber = customer.getPhoneNumber();
        this.name = customer.getName();
        this.email = customer.getEmail();
        this.bike = new BikeDTO(customer.getBike());
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Phone number: " + phoneNumber + ", \n");
        builder.append("Name: " + name + ", \n");
        builder.append("Email: " + email + ", \n");
        builder.append("Bike brand: " + bike.getBikeBrand() + ", \n");
        builder.append("Bike model: " + bike.getBikeModel() + ", \n");
        builder.append("Bike serial number: " + bike.getBikeSerialNo());
        return builder.toString();
    }

    @Override
    public boolean equals(Object otherObj) {
        if (this == otherObj) return true;
        if (!(otherObj instanceof CustomerDTO that)) return false;

        return 
            Objects.equals(phoneNumber, that.phoneNumber) &&
            Objects.equals(name, that.name) &&
            Objects.equals(email, that.email) &&
            Objects.equals(bike, that.bike);
    }  

    /**
     * Returns the name of the customer.
     * 
     * @return The value of <code>name<code>
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the phone number of the customer.
     * 
     * @return The value of <code>phoneNumber<code>
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Returns the email of the customer.
     * 
     * @return The value of <code>email<code>
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the bike of the customer.
     * 
     * @return The value of <code>bike<code>
     */
    public BikeDTO getBike() {
        return bike;
    }
}
