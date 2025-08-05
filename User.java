class User {
    private int userId;
    private String username;
    private String email;

    public User(int userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public void displayDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
    }
}

class Customer extends User {
    public Customer(int userId, String username, String email) {
        super(userId, username, email);
    }

    public void placeOrder(Product product) {
        if (product.getStock() > 0) {
            System.out.println(getUsername() + " placed an order for " + product.getName());
            product.setStock(product.getStock() - 1); // Decrease stock by 1
        } else {
            System.out.println("Sorry, " + product.getName() + " is out of stock.");
        }
    }
}

class Admin extends User {
    public Admin(int userId, String username, String email) {
        super(userId, username, email);
    }

    public void updateProduct(Product product, double newPrice, int newStock) {
        product.setPrice(newPrice);
        product.setStock(newStock);
        System.out.println(getUsername() + " updated the product details.");
        product.displayDetails();
    }
}