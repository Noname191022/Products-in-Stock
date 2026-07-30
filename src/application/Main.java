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

        product.name = name;
        product.price = price;
        product.quantity = quantity;


        System.out.println(product.toString());
       int quantityAdd;
       int quantityRemove;
        do {
           System.out.println();
           System.out.println("Enter the number of products to be added in stock: ");
           quantityAdd = scan.nextInt();
           product.addProducts(quantityAdd);
           System.out.println("Update data: " + product.toString());
           System.out.println();
           System.out.println("Enter the number of products to be removed from stock: ");
           quantityRemove = scan.nextInt();
           product.removeProducts(quantityRemove);
           System.out.println("Update data: " + product.toString());
       } while (quantityAdd != 0 && quantityRemove != 0);

        scan.close();   }
    }
