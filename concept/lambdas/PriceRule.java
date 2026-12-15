package concept.lambdas;

@FunctionalInterface
public interface PriceRule {
    int priceCalculator(int price);
}
