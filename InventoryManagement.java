import java.util.*;

class Product {
    private String name;
    private int quantity;
    private double price;

    Product(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Quantity: " + quantity + ", Price: $" + price;
    }
}

public class InventoryManagement {
    private Map<String, Product> inventory;

    public InventoryManagement() {
        inventory = new HashMap<>();
    }

    public void addProduct(String name, int quantity, double price) {
        if (inventory.containsKey(name)) {
            System.out.println("Product already exists! Updating quantity...");
            Product p = inventory.get(name);
            p.setQuantity(p.getQuantity() + quantity);
        } else {
            inventory.put(name, new Product(name, quantity, price));
            System.out.println("Product added successfully!");
        }
    }

    public void updateProduct(String name, int quantity, double price) {
        if (inventory.containsKey(name)) {
            Product p = inventory.get(name);
            p.setQuantity(quantity);
            p.setPrice(price);
            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    public void removeProduct(String name) {
        if (inventory.containsKey(name)) {
            inventory.remove(name);
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    public void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty!");
        } else {
            System.out.println("\n===== INVENTORY =====");
            for (Product p : inventory.values()) {
                System.out.println(p);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryManagement ims = new InventoryManagement();
        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Remove Product");
            System.out.println("4. Display Inventory");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    ims.addProduct(name, quantity, price);
                    break;

                case 2:
                    System.out.print("Enter product name to update: ");
                    String updateName = sc.nextLine();
                    System.out.print("Enter new quantity: ");
                    int newQty = sc.nextInt();
                    System.out.print("Enter new price: ");
                    double newPrice = sc.nextDouble();
                    ims.updateProduct(updateName, newQty, newPrice);
                    break;

                case 3:
                    System.out.print("Enter product name to remove: ");
                    String removeName = sc.nextLine();
                    ims.removeProduct(removeName);
                    break;

                case 4:
                    ims.displayInventory();
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
