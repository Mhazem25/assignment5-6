public class Product {
    private int productId;
    private String name;
    private double price; // Price should be non-negative
    private int stock;    // Stock should be non-negative

    public Product(int productId, String name, double price, int stock) {
        this.productId = productId;
        this.name = name;
        setPrice(price);  // Validate and set price
        setStock(stock);  // Validate and set stock
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.stock = stock;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Stock: " + stock);
    }
}