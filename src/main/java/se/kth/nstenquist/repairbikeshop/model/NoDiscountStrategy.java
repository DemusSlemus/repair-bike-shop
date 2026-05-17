package se.kth.nstenquist.repairbikeshop.model;

/**
 * A <code>DiscountStrategy<code> where no discount is applied.  
 */
public class NoDiscountStrategy implements DiscountStrategy {

    @Override
    public double addDiscount(double originalCost, Customer customer) {
        return originalCost;
    }
}
