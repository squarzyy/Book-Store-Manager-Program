public class OrderList {
    private Node head;

    // Add new order at the bottom of the list
    public void addOrder(Order order) {
        Node newNode = new Node(order);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Display all orders in the list
    public void displayOrders() {
        if (head == null) {
            System.out.println("Empty Order List:");
            return;
        }

        Node current = head;
        System.out.println("Order List:");
        while (current != null) {
            System.out.println("- " + current.data);
            current = current.next;
        }
    }

    // Count Orders Amount
    public int countOrders() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Delete all Orders
    public void clearOrders() {
        head = null;
        System.out.println("Successfully deleted all orders.");
    }

    // Remove the last order from the list
    public void removeLastOrder() {
        if (head == null) {
            System.out.println("Order list is already empty.");
            return;
        }

        if (head.next == null) {
            System.out.println("Removed last order: " + head.data);
            head = null;
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }

        System.out.println("Removed last order: " + current.next.data);
        current.next = null;
    }


    // Search Orders by customer ID
    public void searchByCustomerID(int id) {
        Node current = head;
        boolean found = false;

        System.out.println("Search Orders with customer ID: " + id);
        while (current != null) {
            if (current.data.customerID == id) {
                System.out.println("- " + current.data);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("Couldn't find any order with customer ID: " + id);
        }
    }

    // Sort Orders by customer ID
    public void sortByCustomerID() {
        head = mergeSortByID(head);
        System.out.println("Successfully sorted list by customer ID.");
    }

    private Node mergeSortByID(Node node) {
        if (node == null || node.next == null) return node;

        Node middle = getMiddle(node);
        Node nextToMiddle = middle.next;
        middle.next = null;

        Node left = mergeSortByID(node);
        Node right = mergeSortByID(nextToMiddle);

        return mergeByID(left, right);
    }

    private Node mergeByID(Node left, Node right) {
        if (left == null) return right;

        if (right == null) return left;

        Node result;
        if (left.data.customerID <= right.data.customerID) {
            result = left;
            result.next = mergeByID(left.next, right);
        } else {
            result = right;
            result.next = mergeByID(left, right.next);
        }
        return result;
    }


    // Search Orders through book title
    public void searchByBookTitle(String title) {
        Node current = head;
        boolean found = false;

        System.out.println("Search Orders with book title: \"" + title + "\"");
        while (current != null) {
            if (current.data.bookTitle.equalsIgnoreCase(title)) {
                System.out.println("- " + current.data);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("Couldn't find any related order with book title \"" + title + "\".");
        }
    }


    // Search Orders through book author
    public void searchByBookAuthor(String author) {
        Node current = head;
        boolean found = false;

        System.out.println("Search Orders with book author: \"" + author + "\"");
        while (current != null) {
            if (current.data.bookAuthor.equalsIgnoreCase(author)) {
                System.out.println("- " + current.data);
                found = true;
            }
            current = current.next;
        }

        if (!found) {
            System.out.println("Couldn't find any related order with book author \"" + author + "\".");
        }
    }

    // Sort list by book titles with merge sort
    public void sortByBookTitle() {
        head = mergeSortByTitle(head);
        System.out.println("Successfully sorted list by book titles.");
    }

    // Sort list by book authors with merge sort
    public void sortByBookAuthor() {
        head = mergeSortByAuthor(head);
        System.out.println("Successfully sorted list by book authors.");
    }

    private Node mergeSortByTitle(Node node) {
        if (node == null || node.next == null) return node;

        Node middle = getMiddle(node);
        Node nextToMiddle = middle.next;
        middle.next = null;

        Node left = mergeSortByTitle(node);
        Node right = mergeSortByTitle(nextToMiddle);

        return mergeByTitle(left, right);
    }

    private Node mergeByTitle(Node left, Node right) {
        if (left == null) return right;
        if (right == null) return left;

        Node result;
        if (left.data.bookTitle.compareToIgnoreCase(right.data.bookTitle) <= 0) {
            result = left;
            result.next = mergeByTitle(left.next, right);
        } else {
            result = right;
            result.next = mergeByTitle(left, right.next);
        }
        return result;
    }

    private Node mergeSortByAuthor(Node node) {
        if (node == null || node.next == null) return node;

        Node middle = getMiddle(node);
        Node nextToMiddle = middle.next;
        middle.next = null;

        Node left = mergeSortByAuthor(node);
        Node right = mergeSortByAuthor(nextToMiddle);

        return mergeByAuthor(left, right);
    }

    private Node mergeByAuthor(Node left, Node right) {
        if (left == null) return right;
        if (right == null) return left;

        Node result;
        if (left.data.bookAuthor.compareToIgnoreCase(right.data.bookAuthor) <= 0) {
            result = left;
            result.next = mergeByAuthor(left.next, right);
        } else {
            result = right;
            result.next = mergeByAuthor(left, right.next);
        }
        return result;
    }

    private Node getMiddle(Node node) {
        if (node == null) return node;
        Node slow = node, fast = node.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
