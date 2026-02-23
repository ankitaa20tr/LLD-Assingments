import java.util.List;

public class BillResult {
    public final List<LineItemDisplay> lineItems;
    public final double subtotal;
    public final double taxPct;
    public final double tax;
    public final double discount;
    public final double total;

    public BillResult(List<LineItemDisplay> lineItems, double subtotal, double taxPct, double tax, double discount, double total) {
        this.lineItems = lineItems;
        this.subtotal = subtotal;
        this.taxPct = taxPct;
        this.tax = tax;
        this.discount = discount;
        this.total = total;
    }
}
