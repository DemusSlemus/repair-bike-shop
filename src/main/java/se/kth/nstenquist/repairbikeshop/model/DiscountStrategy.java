package se.kth.nstenquist.repairbikeshop.model;

/**
 * A stategy interface for adding discounts to repair orders. Classes that 
 * provide a discount algorithm implements this interface.
 */
public interface DiscountStrategy {

    /**
     * Adds a discount to the repair order belonging to the given customer.
     * 
     * @param originalCost The original cost of the repair order.
     * @param customer     The customer related to the repair order.
     * @return             The new discounted cost for the repair order.
     */
    double addDiscount(double originalCost, Customer customer);
}
