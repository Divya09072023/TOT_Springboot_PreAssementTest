package org.example.shoppingcartapplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
@SpringBootApplication
public class ShoppingCartApplication {
    static class Product {
            int id;
            String name;
            String category;
            double price;
            int quantity;

            Product(int id, String name, String category,
                    double price, int quantity) {

                this.id = id;
                this.name = name;
                this.category = category;
                this.price = price;
                this.quantity = quantity;
            }}

    public static void main(String[] args) {
        SpringApplication.run(ShoppingCartApplication.class, args);
        {

            Scanner sc = new Scanner(System.in);

            ArrayList<Product> cart = new ArrayList<>();

            while (true) {

                System.out.println("\n===== SHOPPING CART =====");
                System.out.println("1. Add Product");
                System.out.println("2. Remove Product");
                System.out.println("3. Update Product");
                System.out.println("4. Show Cart");
                System.out.println("5. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category (Clothes/Electronics/Toys): ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        cart.add(new Product(
                                id,
                                name,
                                category,
                                price,
                                quantity));

                        System.out.println("Product Added Successfully");
                        break;

                    case 2:

                        System.out.print("Enter Product ID to Remove: ");
                        int removeId = sc.nextInt();

                        boolean removed = false;

                        for (int i = 0; i < cart.size(); i++) {

                            if (cart.get(i).id == removeId) {
                                cart.remove(i);
                                removed = true;
                                break;
                            }
                        }

                        if (removed)
                            System.out.println("Product Removed Successfully");
                        else
                            System.out.println("Product Not Found");

                        break;

                    case 3:

                        System.out.print("Enter Product ID to Update: ");
                        int updateId = sc.nextInt();

                        boolean found = false;

                        for (Product p : cart) {

                            if (p.id == updateId) {

                                System.out.print("Enter New Quantity: ");
                                p.quantity = sc.nextInt();

                                found = true;

                                System.out.println("Product Updated Successfully");
                                break;
                            }
                        }

                        if (!found)
                            System.out.println("Product Not Found");

                        break;

                    case 4:

                        Collections.sort(cart,
                                Comparator.comparing(product -> product.name));

                        System.out.println("\n------------------------------------------------");
                        System.out.println("ID\tNAME\tCATEGORY\tPRICE\tQTY");
                        System.out.println("------------------------------------------------");

                        for (Product p : cart) {

                            System.out.println(
                                    p.id + "\t" +
                                            p.name + "\t" +
                                            p.category + "\t\t" +
                                            p.price + "\t" +
                                            p.quantity);
                        }

                        break;

                    case 5:

                        System.out.println("Thank You!");
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }
        }
    }}