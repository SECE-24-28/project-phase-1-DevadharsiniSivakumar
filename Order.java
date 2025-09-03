import java.io.FileWriter;
import java.io.IOException;

public class Order {
    int orderId;
    Customer customer;
    Product product;
    int quantity;

    Order(int orderId, Customer customer, Product product, int quantity) {
        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
    }

    double getTotalPrice() {
        return product.price * quantity;
    }

    void saveToFile() {
        try (FileWriter writer = new FileWriter("orders.txt", true)) {
            writer.write("Order ID: " + orderId + "\n");
            writer.write("Customer: " + customer.name + "\n");
            writer.write("Product: " + product.productName + "\n");
            writer.write("Quantity: " + quantity + "\n");
            writer.write("Total: " + getTotalPrice() + "\n");
            writer.write("--------------------\n");
        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }
}

