import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager manager = new OrderManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n|=====: BOOK ORDER SYSTEM :=====|");
            System.out.println("1. Add new order");
            System.out.println("2. Display all orders");

            System.out.println("\n|=====: SEARCH :=====|");
            System.out.println("3. Search by customer ID");
            System.out.println("4. Search by book title");
            System.out.println("5. Search by book author");

            System.out.println("\n|=====: SORT :=====|");
            System.out.println("6. Sort by customer ID");
            System.out.println("7. Sort by book title");
            System.out.println("8. Sort by book author");

            System.out.println("\n|=====: PROCESS :=====|");
            System.out.println("9. Undo last order");
            System.out.println("10. Process next order (FIFO)");
            System.out.println("11. Clear all orders");

            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                // Add new Order
                case 1:
                    System.out.print("Customer ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Customer name: ");
                    String name = scanner.nextLine();

                    System.out.print("Book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Book author: ");
                    String author = scanner.nextLine();

                    System.out.print("Quantity: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine();

                    manager.addOrder(new Order(id, name, title, author, qty));
                    break;

                // Display all Orders
                case 2:
                    manager.displayOrders();
                    break;

                //Search Orders by customer ID
                case 3:
                    System.out.print("Enter customer ID to search: ");
                    int searchID = scanner.nextInt();
                    scanner.nextLine();
                    manager.searchByCustomerID(searchID);
                    break;

                // Search by book title
                case 4:
                    System.out.print("Enter book title to search: ");
                    String searchTitle = scanner.nextLine();
                    manager.searchByTitle(searchTitle);
                    break;
                // Search by book author
                case 5:
                    System.out.print("Enter book author to search: ");
                    String searchAuthor = scanner.nextLine();
                    manager.searchByAuthor(searchAuthor);
                    break;

                // Search Orders by Customer ID
                case 6:
                    manager.sortOrdersByCustomerID();
                    break;
                // Search Orders by Book Title
                case 7:
                    manager.sortOrdersByTitle();
                    break;
                // Search Orders by Book Author
                case 8:
                    manager.sortOrdersByAuthor();
                    break;
                // Undo the Last Order
                case 9:
                    manager.undoLastOrder();
                    break;
                // Process next Order
                case 10:
                    manager.processNextOrder();
                    break;
                // Clear all Orders
                case 11:
                    manager.clearAllOrders();
                    break;
                // Exit Program
                case 0:
                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
