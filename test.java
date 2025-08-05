public class test
{
    public static void main(String[] args)
    {
        Product product1 = new Product(101, "Laptop", 999.99, 5);
        product1.displayDetails();

        try {
            product1.setPrice(-100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


        Customer customer = new Customer(1, "Hazem", "hazem@gmail.com");
        customer.displayDetails();
        customer.placeOrder(product1);

        Admin admin = new Admin(2, "Mohamed", "mohamed@gmail.com");
        admin.displayDetails();
        admin.updateProduct(product1, 899.99, 10);
    }
}