import java.util.*;

public class CafeteriaSystem {
    private final Map<String, MenuItem> menu = new LinkedHashMap<>();
    private final BillingCalculator billingCalculator;
    private final InvoiceFormatter invoiceFormatter;
    private final InvoiceStore store;
    private int invoiceSeq = 1000;

    public CafeteriaSystem(BillingCalculator billingCalculator, InvoiceFormatter invoiceFormatter, InvoiceStore store) {
        this.billingCalculator = billingCalculator;
        this.invoiceFormatter = invoiceFormatter;
        this.store = store;
    }

    public void addToMenu(MenuItem i) { menu.put(i.id, i); }

    public void checkout(String customerType, List<OrderLine> lines) {
        String invId = "INV-" + (++invoiceSeq);
        BillResult bill = billingCalculator.compute(menu, lines, customerType);
        String printable = invoiceFormatter.format(invId, bill);

        System.out.print(printable);
        store.save(invId, printable);
        System.out.println("Saved invoice: " + invId + " (lines=" + store.countLines(invId) + ")");
    }
}
