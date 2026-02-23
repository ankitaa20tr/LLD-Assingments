import java.util.*;

public class HostelFeeCalculator {
    private final RoomPricePolicy roomPricePolicy;
    private final AddOnPricePolicy addOnPricePolicy;
    private final FakeBookingRepo repo;

    public HostelFeeCalculator(RoomPricePolicy roomPricePolicy, AddOnPricePolicy addOnPricePolicy, FakeBookingRepo repo) {
        this.roomPricePolicy = roomPricePolicy;
        this.addOnPricePolicy = addOnPricePolicy;
        this.repo = repo;
    }

    public void process(BookingRequest req) {
        Money monthly = calculateMonthly(req);
        Money deposit = new Money(5000.00);

        ReceiptPrinter.print(req, monthly, deposit);

        String bookingId = "H-" + (7000 + new Random(1).nextInt(1000));
        repo.save(bookingId, req, monthly, deposit);
    }

    private Money calculateMonthly(BookingRequest req) {
        double base = roomPricePolicy.getBaseMonthly(req.roomType);
        double add = 0.0;
        for (AddOn a : req.addOns) {
            add += addOnPricePolicy.getMonthlyFor(a);
        }
        return new Money(base + add);
    }
}
