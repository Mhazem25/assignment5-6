public class main
{
    public static void main(String[] args) {
        User customer = new Customer("Hazem ", "Hazem@example.com");
        User admin = new Admin("Mohamed", "Mohamed@example.com");

        customer.getUserDetails();
        ((Customer) customer).placeOrder(101);
        ((Customer) customer).placeOrder(101, 5);

        admin.getUserDetails();

        Payment creditCardPayment = new CreditCardPayment("1234-5678-9012-3456");
        Payment paypalPayment = new PayPalPayment("paypal@example.com");

        creditCardPayment.processPayment();
        creditCardPayment.validateCard();

        paypalPayment.processPayment();
        paypalPayment.validateCard();
    }
}
