class User
{
    String name;
    String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void getUserDetails() {
        System.out.println("User Name: " + name);
        System.out.println("User Email: " + email);
    }
}

class Customer extends User {
    public Customer(String name, String email) {
        super(name, email);
    }

    @Override
    public void getUserDetails() {
        System.out.println("Customer Name: " + name);
        System.out.println("Customer Email: " + email);
    }

    public void placeOrder(int productId) {
        System.out.println("Placing order for Product ID: " + productId);
    }

    public void placeOrder(int productId, int quantity) {
        System.out.println("Placing order for Product ID: " + productId + " with Quantity: " + quantity);
    }
}

class Admin extends User {
    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public void getUserDetails() {
        System.out.println("Admin Name: " + name);
        System.out.println("Admin Email: " + email);
    }

}