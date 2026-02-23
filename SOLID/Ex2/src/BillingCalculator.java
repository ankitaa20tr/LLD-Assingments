import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BillingCalculator {
    private final TaxPolicy taxPolicy;
    private final DiscountPolicy discountPolicy;

    public BillingCalculator(TaxPolicy taxPolicy, DiscountPolicy discountPolicy) {
        this.taxPolicy = taxPolicy;
        this.discountPolicy = discountPolicy;
    }

    public BillResult compute(Map<String, MenuItem> menu, List<OrderLine> lines, String customerType) {
        List<LineItemDisplay> lineItems = new ArrayList<>();
        double subtotal = 0.0;
        for (OrderLine l : lines) {
            MenuItem item = menu.get(l.itemId);
            double lineTotal = item.price * l.qty;
            subtotal += lineTotal;
            lineItems.add(new LineItemDisplay(item.name, l.qty, lineTotal));
        }

        double taxPct = taxPolicy.getTaxPercent(customerType);
        double tax = subtotal * (taxPct / 100.0);
        double discount = discountPolicy.getDiscountAmount(customerType, subtotal, lines.size());
        double total = subtotal + tax - discount;

        return new BillResult(lineItems, subtotal, taxPct, tax, discount, total);
    }
}
