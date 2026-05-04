package se.kth.nstenquist.repairbikeshop.integration;

import java.util.Objects;
import se.kth.nstenquist.repairbikeshop.model.Bike;

/**
 * Contains information about a single bike instance, immutable.
 */
public class BikeDTO {
    private final String bikeBrand;
    private final String bikeModel;
    private final String bikeSerialNo;

    /**
     * Creates a new instance.
     * 
     * @param bike The particular bike representation.
     */
    public BikeDTO(Bike bike) {
        this.bikeBrand = bike.getBikeBrand();
        this.bikeModel = bike.getBikeModel();
        this.bikeSerialNo = bike.getBikeSerialNo();
    }

    @Override
    public boolean equals(Object otherObj) {
        if (this == otherObj) return true;
        if (!(otherObj instanceof BikeDTO that)) return false;

        return 
            Objects.equals(bikeBrand, that.bikeBrand) &&
            Objects.equals(bikeModel, that.bikeModel) &&
            Objects.equals(bikeSerialNo, that.bikeSerialNo);
    }

    /**
     * Returns the bike brand of the customers bike.
     * 
     * @return The value of <code>bikeBrand<code>
     */
    public String getBikeBrand() {
        return bikeBrand;
    }

    /**
     * Returns the bike model of the customers bike.
     * 
     * @return The value of <code>bikeModel<code>
     */
    public String getBikeModel() {
        return bikeModel;
    }

    /**
     * Returns the email of the customer.
     * 
     * @return The value of <code>bikeSerialNo<code>
     */
    public String getBikeSerialNo() {
        return bikeSerialNo;
    }
}
