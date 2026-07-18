import java.util.*;

/**
 * Product class encapsulates supermarket item details.
 * Implements Comparable to define default sorting by Stock Level (lowest stock first for restocking alerts).
 */
class Product implements Comparable<Product> {
    private String id; 
    private String name;
    private double price;
    private int stockQuantity;

    public Product(String id, String name, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    @Override
    public int compareTo(Product other) {
        // Sort ascending by stock quantity so the lowest stock is always at the top of the PriorityQueue
        return Integer.compare(this.stockQuantity, other.stockQuantity);
    }

    @Override
    public String toString() {
        return String.format("ID: %-10s | Product: %-20s | Price: $%-7.2f | Stock: %d", id, name, price, stockQuantity);
    }
}

public class SupermarketSystem {
    private static List<Product> inventory = new ArrayList<>();
    private static PriorityQueue<Product> restockQueue = new PriorityQueue<>();
    private static Stack<String> undoStack = new Stack<>();
    private static Scanner scanner = new Scanner(System.in);
    
    // Counter for auto-generating Product IDs
    private static int idCounter = 1000; 

    public static void main(String[] args) {
        while (true) {
            printMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                handleChoice(choice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===========================================");
        System.out.println("   SUPERMARKET INVENTORY SYSTEM MENU       ");
        System.out.println("===========================================");
        System.out.println("1. | Add New Product :");
        System.out.println("2. | View Full Inventory :");
        System.out.println("3. | Search Product by ID :");
        System.out.println("4. | Delete Product :");
        System.out.println("5. | Update Product Stock/Price :");        
        System.out.println("6. | Sort Inventory by Name :");        
        System.out.println("7. | Restock Alert (View Lowest Stock Item) :");        
        System.out.println("8. | Undo Last Action :");        
        System.out.println("9. | Exit System :");
        System.out.print("Enter Choice: ");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1 -> addProduct();
            case 2 -> {
                if (inventory.isEmpty()) System.out.println("Inventory is currently empty.");
                else inventory.forEach(System.out::println);
            }
            case 3 -> searchProduct();
            case 4 -> deleteProduct();
            case 5 -> updateProduct();
            case 6 -> sortByName();
            case 7 -> showLowestStock();
            case 8 -> undo();
            case 9 -> {
                System.out.println("Shutting down Supermarket System. Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice. Please select from the menu.");
        }
    }

    private static void addProduct() {
        try {
            String id = "";
            System.out.println("\n--- Product ID Options ---");
            System.out.println("  1. Auto-generate ID (e.g., PRD-1001)");
            System.out.println("  2. Enter Custom ID");
            System.out.print("Select ID Option: ");
            
            int idChoice = Integer.parseInt(scanner.nextLine());
            
            if (idChoice == 1) {
                idCounter++;
                id = "PRD-" + idCounter;
                System.out.println("Generated Product ID: " + id);
            } else {
                System.out.print("Enter Custom ID: ");
                id = scanner.nextLine();
            }
            
            // Validate Duplicate ID
            final String finalId = id; 
            if (inventory.stream().anyMatch(p -> p.getId().equalsIgnoreCase(finalId))) {
                System.out.println("Error: A product with this ID already exists!");
                return;
            }

            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Unit Price ($): ");
            double price = Double.parseDouble(scanner.nextLine());
            if (price < 0) throw new Exception("Price cannot be negative.");

            System.out.print("Enter Initial Stock Quantity: ");
            int stock = Integer.parseInt(scanner.nextLine());
            if (stock < 0) throw new Exception("Stock cannot be negative.");

            Product newProduct = new Product(id, name, price, stock);
            inventory.add(newProduct);
            restockQueue.add(newProduct);
            
            undoStack.push("Added Product: " + id + " (" + name + ")");
            System.out.println("Product Successfully Added to Inventory.");
        } catch (Exception e) {
            System.out.println("Input Error: " + e.getMessage());
        }
    }

    private static void searchProduct() {
        System.out.print("Enter Product ID to search: ");
        String id = scanner.nextLine();
        inventory.stream().filter(p -> p.getId().equalsIgnoreCase(id)).findFirst()
             .ifPresentOrElse(System.out::println, () -> System.out.println("Product not found in inventory."));
    }

    private static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        String id = scanner.nextLine();
        
        Optional<Product> productToRemove = inventory.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst();

        if (productToRemove.isPresent()) {
            inventory.remove(productToRemove.get());
            restockQueue.remove(productToRemove.get());
            undoStack.push("Deleted Product: " + id);
            System.out.println("Product successfully deleted.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        String id = scanner.nextLine();
        
        for (Product p : inventory) {
            if (p.getId().equalsIgnoreCase(id)) {
                try {
                    System.out.print("Enter New Product Name (Press Enter to keep '" + p.getName() + "'): ");
                    String newName = scanner.nextLine();
                    if (!newName.trim().isEmpty()) {
                        p.setName(newName);
                    }

                    System.out.print("Enter New Price (Current: $" + p.getPrice() + "): ");
                    String priceInput = scanner.nextLine();
                    if (!priceInput.trim().isEmpty()) {
                        p.setPrice(Double.parseDouble(priceInput));
                    }

                    System.out.print("Enter New Stock Quantity (Current: " + p.getStockQuantity() + "): ");
                    String stockInput = scanner.nextLine();
                    if (!stockInput.trim().isEmpty()) {
                        p.setStockQuantity(Integer.parseInt(stockInput));
                    }

                    // Re-add to priority queue to resort it based on the new stock level
                    restockQueue.remove(p);
                    restockQueue.add(p);
                    
                    undoStack.push("Updated Product: " + id);
                    System.out.println("Product updated successfully.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: Invalid number format entered. Update failed.");
                }
                return;
            }
        }
        System.out.println("Product not found.");
    }

    private static void sortByName() {
        System.out.println("\n--- Inventory Sorted by Name ---");
        inventory.stream().sorted(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER))
                 .forEach(System.out::println);
    }

    private static void showLowestStock() {
        Product mostNeeded = restockQueue.peek();
        if (mostNeeded != null) {
            System.out.println("\n--- URGENT RESTOCK ALERT ---");
            System.out.println("Item with lowest stock: \n" + mostNeeded);
        } else {
            System.out.println("Inventory is empty. No restocking needed.");
        }
    }

    private static void undo() {
        if (!undoStack.isEmpty()) {
            System.out.println("System Reverted Action: " + undoStack.pop());
            System.out.println("(Note: To fully implement structural undo, state restoration logic would be placed here)");
        } else {
            System.out.println("No actions left in system history to undo.");
        }
    }
}