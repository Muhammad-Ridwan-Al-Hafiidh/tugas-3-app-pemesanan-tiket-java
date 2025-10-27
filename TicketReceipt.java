import java.time.LocalDateTime;

public class TicketReceipt {
    private String receiptId;
    private LocalDateTime issuedAt;
    private String bookingId;
    private double amount;

    public TicketReceipt(String receiptId, String bookingId, double amount) {
        this.receiptId = receiptId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.issuedAt = LocalDateTime.now();
    }

    public String getReceiptId() { return receiptId; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public String getBookingId() { return bookingId; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return String.format("Receipt[%s] booking=%s amount=%.2f issued=%s", receiptId, bookingId, amount, issuedAt);
    }
}
