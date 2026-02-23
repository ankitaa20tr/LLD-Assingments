public class DefaultAddOnPricePolicy implements AddOnPricePolicy {
    @Override
    public double getMonthlyFor(AddOn addOn) {
        if (addOn == AddOn.MESS) return 1000.0;
        if (addOn == AddOn.LAUNDRY) return 500.0;
        if (addOn == AddOn.GYM) return 300.0;
        return 0.0;
    }
}
