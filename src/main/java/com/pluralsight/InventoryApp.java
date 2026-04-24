package com.pluralsight;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class InventoryApp {

    // The inventory map: product name (lowercase) -> Product object
    private Map<String, Product> inventory = new HashMap<>();

    public static void main(String[] args) {
        InventoryApp app = new InventoryApp();
        app.run();
    }

    public void run() {
        System.out.println("===========================================");
        System.out.println("       Search Inventory - HashMap App      ");
        System.out.println("===========================================");
        System.out.println("This is Case Sensitive! make sure to start with a Capital letter!!");

        loadInventory();

        System.out.println("Inventory loaded: " + inventory.size() + " products found.\n");

        // da loop
        Scanner scanner = new Scanner(System.in);
        String searchAgain = "yes";

        while (searchAgain.equalsIgnoreCase("yes") || searchAgain.equalsIgnoreCase("y")) {
            System.out.print("Enter product name to search: ");
            String searchTerm = scanner.nextLine().trim();

            searchProduct(searchTerm);

            System.out.print("\nDo you want to search again? (yes/no): ");
            searchAgain = scanner.nextLine().trim();
        }

        System.out.println("\nThank you for using the Inventory Search. Goodbye!");
        scanner.close();
    }

    public void loadInventory() {
        // Load from classpath so it works whether run from IDE or JAR
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("Inventory.csv");
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 3) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }

                String name     = parts[0].trim();
                double price    = Double.parseDouble(parts[1].trim());
                int    quantity = Integer.parseInt(parts[2].trim());

                Product product = new Product(name, price, quantity);

                inventory.put(name.toLowerCase(), product);
            }

        } catch (Exception e) {
            System.out.println("Error loading inventory: " + e.getMessage());
        }
    }

    public void searchProduct(String searchTerm) {
        Product found = inventory.get(searchTerm.toLowerCase());
        System.out.println("-------------------------------------------");
        if (found != null) {
            System.out.println("Product Found:");
            System.out.println("  Name     : " + found.getName());
            System.out.printf( "  Price    : $%.2f%n", found.getPrice());
            System.out.println("  Quantity : " + found.getQuantity());
        } else {
            System.out.println("Product \"" + searchTerm + "\" not found in inventory.");
        }
        System.out.println("-------------------------------------------");
    }
}