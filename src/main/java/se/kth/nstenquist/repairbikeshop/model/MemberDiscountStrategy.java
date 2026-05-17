package se.kth.nstenquist.repairbikeshop.model;

/**
 * A <code>DiscountStrategy<code> where a 5% discount is applied to customers
 * who are members. For every fifth repair order an additional discount up to
 * 2000 SEK will be applied to customer members.
 */
public class MemberDiscountStrategy implements DiscountStrategy {

    @Override
    public double addDiscount(double originalCost, Customer customer) {
        double discountedCost = originalCost * 0.95;

        if (customer.getCompletedRepairOrders() > 0 &&
            customer.getCompletedRepairOrders() % 5 == 0) {
                
            discountedCost -= 2000;

            if (discountedCost < 0) {
                discountedCost = 0;
            }
        }
        return discountedCost;
    }
}
