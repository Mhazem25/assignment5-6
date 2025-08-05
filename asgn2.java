interface Payment
{
    void processPayment();
    void validateCard();
}

class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing payment via Credit Card: " + cardNumber);
    }

    @Override
    public void validateCard() {
        System.out.println("Validating Credit Card: " + cardNumber);
    }
}

class PayPalPayment implements Payment
{
    private String paypalEmail;

    public PayPalPayment(String paypalEmail)
    {
        this.paypalEmail = paypalEmail;
    }

    @Override
    public void processPayment()
    {
        System.out.println("Processing payment via PayPal: " + paypalEmail);
    }

    @Override
    public void validateCard()
    {
        System.out.println("No card validation needed for PayPal.");
    }
}
