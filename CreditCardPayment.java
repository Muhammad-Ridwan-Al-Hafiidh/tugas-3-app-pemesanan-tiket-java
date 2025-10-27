public class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) { this.cardNumber = cardNumber; }

    @Override
    public boolean pay(double amount) {
        // Dummy implementation: accept if card length 16
        if (cardNumber != null && cardNumber.length() == 16) {
            System.out.println("Paid " + amount + " with card ending " + cardNumber.substring(cardNumber.length()-4));
            return true;
        }
        System.out.println("Payment failed: invalid card");
        return false;
    }
}
