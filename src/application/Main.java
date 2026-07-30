package application;
import java.util.Scanner;
import entities.Product;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Product product = new Product();
        System.out.println("Enter product Data: ");
        System.out.print("Name:");
        String name = scan.next();
        System.out.print("Price:");
        double price = scan.nextDouble();
        System.out.print("Quantity:");
        int quantity = scan.nextInt();

        System.out.println(product.name + " , " + product.price + " , " + product.quantity);

        scan.close();   }
    }
