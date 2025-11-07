import java.util.*;
class Product {
    private int productId;
    private String productName;
    private int quantityInStock;
    private double unitPrice;

    // Parameterized constructor
    public Product(int productId, String productName, int quantityInStock, double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantityInStock = quantityInStock;
        this.unitPrice = unitPrice;
    }
    public void updateQuantity(int qty) {
        this.quantityInStock += qty;
    }
    public void updateUnitPrice(double price) {
        this.unitPrice = price;
    }
    public double calculateInventoryValue() {
        return quantityInStock * unitPrice;
    }
    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity in Stock: " + quantityInStock);
        System.out.println("Unit Price: " + unitPrice);
        System.out.println("Total Inventory Value: " + calculateInventoryValue());
        System.out.println("-----------------------------------");
    }
}

public class ProductInventory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        Product[] products = new Product[n];
        // Input product details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Product " + (i + 1) + ":");
            System.out.print("Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Product Name: ");
            String name = sc.nextLine();
            System.out.print("Quantity in Stock: ");
            int qty = sc.nextInt();
            System.out.print("Unit Price: ");
            double price = sc.nextDouble();
            products[i] = new Product(id, name, qty, price);
        }
        for (int i = 0; i < n; i++) {
            System.out.println("\nUpdating details for " + products[i].getClass().getSimpleName() + " " + (i + 1) + ":");
            System.out.print("Enter quantity to add/remove (use negative to decrease): ");
            int qtyChange = sc.nextInt();
            products[i].updateQuantity(qtyChange);

            System.out.print("Enter new unit price: ");
            double newPrice = sc.nextDouble();
            products[i].updateUnitPrice(newPrice);
        }
        System.out.println("\n--- Product Details ---");
        for (Product p : products) {
            p.displayProduct();
        }
        sc.close();
    }
}
