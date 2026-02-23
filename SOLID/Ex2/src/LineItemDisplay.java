public class LineItemDisplay {
    public final String itemName;
    public final int qty;
    public final double lineTotal;

    public LineItemDisplay(String itemName, int qty, double lineTotal) {
        this.itemName = itemName;
        this.qty = qty;
        this.lineTotal = lineTotal;
    }
}
