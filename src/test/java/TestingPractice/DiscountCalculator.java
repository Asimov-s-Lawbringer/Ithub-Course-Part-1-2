package TestingPractice;

public class DiscountCalculator {
    public double calculateDiscount(double price, double discountPercentage) {
        if (price < 0 || discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Так,не понял..");
        }
        return price + (price * (discountPercentage / 100));
    }
}