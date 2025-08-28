import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class OrderManager {
    private OrderList orderList = new OrderList(); // Linked List
    private Stack<Order> orderHistory = new Stack<>(); // Stack for history storing
    private Queue<Order> orderQueue = new LinkedList<>(); // Queue to process FIFO

    private static final int MAX_ORDERS = 10;

    // Add Order
    public void addOrder(Order order) {
        if (orderList.countOrders() < MAX_ORDERS) {
            orderList.addOrder(order);
            orderHistory.push(order);
            orderQueue.offer(order);
            System.out.println("Order added successfully.");
        } else {
            System.out.println("Cannot add more orders. Maximum reached.");
        }
    }

    // Undo the latest Order
    public void undoLastOrder() {
        if (!orderHistory.isEmpty()) {
            Order lastOrder = orderHistory.pop();
            orderList.removeLastOrder();
            System.out.println("Undo last order: " + lastOrder);
        } else {
            System.out.println("No order to undo.");
        }
    }

    // Process Orders with FIFO
    public void processNextOrder() {
        if (!orderQueue.isEmpty()) {
            Order nextOrder = orderQueue.poll();
            System.out.println("Processing order: " + nextOrder);
        } else {
            System.out.println("No orders in queue.");
        }
    }

    // Display all Orders
    public void displayOrders() {
        orderList.displayOrders();
    }

    // Sort by Book Titles
    public void sortOrdersByTitle() {
        orderList.sortByBookTitle();
    }

    // Sort by Author Names
    public void sortOrdersByAuthor() {
        orderList.sortByBookAuthor();
    }

    // Sort by Customer ID
    public void sortOrdersByCustomerID() {
        orderList.sortByCustomerID();
    }

    // Search by Book Titles
    public void searchByTitle(String title) {
        orderList.searchByBookTitle(title);
    }

    // Search by Author Names
    public void searchByAuthor(String author) {
        orderList.searchByBookAuthor(author);
    }

    // Search by Customer ID
    public void searchByCustomerID(int id) {
        orderList.searchByCustomerID(id);
    }

    // Delete all Orders
    public void clearAllOrders() {
        orderList.clearOrders();
        orderHistory.clear();
        orderQueue.clear();
        System.out.println("All orders cleared.");
    }
}
