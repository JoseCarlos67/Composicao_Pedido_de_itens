package application;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

import java.io.ByteArrayInputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Locale.setDefault(Locale.US);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String fakeInputString = "jose\ncarlos@gmail.com\n10/02/2002\nPROCESSING\n1\nmouse\n10.00\n1";
        ByteArrayInputStream fakeInput = new ByteArrayInputStream(fakeInputString.getBytes());
        System.setIn(fakeInput);

        Scanner scanner = new Scanner(System.in);

        Client client = registerClient(scanner, dtf);

        Order order = registerOrder(client, scanner);

        System.out.println();
        System.out.println("ORDER SUMMARY:");
        System.out.println(order);

        scanner.close();
    }

    private static Client registerClient(Scanner scanner, DateTimeFormatter dtf) throws ParseException {
        System.out.println("Enter client data:");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Birth date (DD/MM/YYYY): ");
        LocalDate birthDate = LocalDate.parse(scanner.next(), dtf);

        Client client = new Client(name, email, birthDate);
        return client;
    }

    private static Order registerOrder(Client client, Scanner scanner) {
        System.out.println("\nEnter order data:");
        System.out.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(scanner.next());

        Order order = new Order(LocalDate.now(), status, client);

        System.out.print("How many items to this order? ");
        int n = scanner.nextInt();
        OrderItem orderItem;
        for (int i=1; i<=n; i++) {
            System.out.println("Enter #" + i + " item data:");
            System.out.print("Product name: ");
            scanner.nextLine();
            String productName = scanner.nextLine();
            System.out.print("Product price: ");
            double productPrice = scanner.nextDouble();

            Product product = new Product(productName, productPrice);

            System.out.print("Quantity: ");
            byte quantity = scanner.nextByte();

            orderItem  = new OrderItem(quantity, productPrice, product);

            order.addItem(orderItem);
        }

        return order;
    }
}