package se.kth.nstenquist.repairbikeshop.model;

/**
 * Represents a particular customers bike. 
 */
public class Bike {
    private String bikeBrand;
    private String bikeModel;
    private String bikeSerialNo;

    /**
     * Creates a new instance.
     * 
     * @param bikeBrand    The bike brand.
     * @param bikeModel    The bike model. 
     * @param bikeSerialNo The bike serial number.
     */
    public Bike(String bikeBrand, String bikeModel, String bikeSerialNo) {
        this.bikeBrand = bikeBrand;
        this.bikeModel = bikeModel;
        this.bikeSerialNo = bikeSerialNo;
    }

    /** 
     * Get the value of <code>bikeBrand<code>
     * 
     * @return the value of <code>bikeBrand<code>
     */
    public String getBikeBrand() {
        return bikeBrand;
    }

    /** 
     * Get the value of <code>bikeModel<code>
     * 
     * @return the value of <code>bikeModel<code>
     */
     public String getBikeModel() {
        return bikeModel;
    }

    /** 
     * Get the value of <code>bikeSerialNo<code>
     * 
     * @return the value of <code>bikeSerialNo<code>
     */
     public String getBikeSerialNo() {
        return bikeSerialNo;
    }
}
