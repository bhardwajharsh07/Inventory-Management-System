import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        while (true) {
            System.out.println("\n======= Inventory Menu =======\n");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display All Products");
            System.out.println("5. Undo Last Action");
            System.out.println("6. Search Product (ID/Name)");
            System.out.println("7. Sort by Name");
            System.out.println("8. Sort by Price");
            System.out.println("9. Reset (by ID)");
            System.out.println("10. Check Low Stock");
            System.out.println("11. Exit");
            System.out.println("\n==============================\n");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    manager.addProduct(name, category, price, quantity);
                    break;

                case 2:
                    System.out.print("Enter ID or Name to update: ");
                    String key = sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    System.out.print("Enter New Quantity: ");
                    int newQuantity = sc.nextInt();

                    manager.updateProduct(key, newName, newCategory, newPrice, newQuantity);
                    manager.displayAll();
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();

                    manager.deleteByProductID(deleteId);
                    break;

                case 4:
                    manager.displayAll();
                    break;

                case 5:
                    manager.undo();
                    manager.displayAll();
                    break;

                case 6:
                    System.out.print("Enter ID or Name to search: ");
                    String keyword = sc.nextLine();

                    manager.searchProduct(keyword);
                    break;

                case 7:
                    manager.sortByName();
                    manager.displayAll();
                    break;

                case 8:
                    manager.sortByPrice();
                    manager.displayAll();
                    break;

                case 9:
                    manager.resetSortByID();
                    manager.displayAll();
                    break;

                case 10:
                    System.out.print("Enter stock threshold: ");
                    int threshold = sc.nextInt();

                    manager.checkLowStock(threshold);
                    break;

                case 11:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
