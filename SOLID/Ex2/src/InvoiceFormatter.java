public class InvoiceFormatter {
    public String format(String invId, BillResult bill) {
        StringBuilder out = new StringBuilder();
        out.append("Invoice# ").append(invId).append("\n");
        for (LineItemDisplay l : bill.lineItems) {
            out.append(String.format("- %s x%d = %.2f\n", l.itemName, l.qty, l.lineTotal));
        }
        out.append(String.format("Subtotal: %.2f\n", bill.subtotal));
        out.append(String.format("Tax(%.0f%%): %.2f\n", bill.taxPct, bill.tax));
        out.append(String.format("Discount: -%.2f\n", bill.discount));
        out.append(String.format("TOTAL: %.2f\n", bill.total));
        return out.toString();
    }
}
