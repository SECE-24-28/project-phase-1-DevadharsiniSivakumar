public class Customer {
    int customerId;
    String name;

    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    void display() {
        System.out.println(customerId + " - " + name);
    }
}
