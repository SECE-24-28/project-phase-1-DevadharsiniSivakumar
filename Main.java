import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //customer input
        System.out.print("Enter number of customers: ");
        int cCount = sc.nextInt();
        Customer[] customers = new Customer[cCount];

        
        for (int i = 0; i < cCount; i++) {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();
            customers[i] = new Customer(id, name);
        }

        // products input
        System.out.print("\nEnter number of products: ");
        int pCount = sc.nextInt();
        Product[] products = new Product[pCount];

        for (int i = 0; i < pCount; i++) {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            String pname = sc.nextLine();
            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();
            products[i] = new Product(id, pname, price);
        }

        int orderCounter = 1;

        while (true) {
            System.out.println("\n--- Order Management ---");
            System.out.println("1. Place Order");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                // Choose Customer
                System.out.println("\nSelect Customer:");
                for (int i = 0; i < cCount; i++) {
                    System.out.print((i + 1) + ". ");
                    customers[i].display();
                }
                int custChoice = sc.nextInt();
                Customer selectedCustomer = customers[custChoice - 1];

                // Choose Product
                System.out.println("\nSelect Product:");
                for (int i = 0; i < pCount; i++) {
                    System.out.print((i + 1) + ". ");
                    products[i].display();
                }
                int prodChoice = sc.nextInt();
                Product selectedProduct = products[prodChoice - 1];

                // Quantity
                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                // Create order
                Order order = new Order(orderCounter++, selectedCustomer, selectedProduct, qty);

                System.out.println("\nOrder Placed!");
                System.out.println("Customer: " + order.customer.name);
                System.out.println("Product: " + order.product.productName);
                System.out.println("Quantity: " + order.quantity);
                System.out.println("Total: " + order.getTotalPrice());

                order.saveToFile();
                System.out.println("Order saved to file!");
            } else {
                System.out.println("Exiting...");
                break;
            }
        }
        sc.close();
    }
}

