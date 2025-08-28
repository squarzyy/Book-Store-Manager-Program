public class Order {
    int customerID;
    String customerName;
    String bookTitle;
    String bookAuthor;
    int quantity;

    public Order(int customerID, String customerName, String bookTitle,String bookAuthor ,int quantity) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID:" + customerID + " | " + customerName + " - " + bookTitle + " | " + bookAuthor + " x"+ quantity;
    }
}

