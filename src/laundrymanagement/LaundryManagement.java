/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package laundrymanagement;

import java.util.Scanner;

public class LaundryManagement {

    private static Scanner sc = new Scanner(System.in);
    private static boolean running = true;
    
    public static void main(String[] args) {
        
        while (running) {
            showMainMenu();
        }
        System.out.println("\nThank you for using Laundry Management System!");
    }

    private static void showMainMenu() {
        System.out.println("==============================");
        System.out.println("   LAUNDRY MANAGEMENT SYSTEM  ");
        System.out.println("==============================");
        System.out.println("1. Manage Customers");
        System.out.println("2. Manage Services");
        System.out.println("3. Manage Orders");
        System.out.println("4. View Reports");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");

        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        switch (choice) {
            case 1:
                showCustomerMenu();
                break;
            case 2:
                showServiceMenu();
                break;
            case 3:
                showOrderMenu();
                break;
            case 4:
                showReportMenu();
                break;
            case 5:
                running = false;
                break;
            default:
                System.out.println("Invalid choice! Try again.\n");
        }
    }

    // CUSTOMER MENU
    private static void showCustomerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------ CUSTOMER MENU ------");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back to Main Menu");
            System.out.print("Select: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter contact number: ");
                    String contact = sc.nextLine();
                    // You’ll later call CustomerDataService.addCustomer(name, contact)
                    System.out.println("Customer added successfully!");
                    break;
                case 2:
                    System.out.println("Displaying all customers...");
                    // TODO: Display customer list
                    break;
                case 3:
                    System.out.println("Updating customer...");
                    // TODO: Update logic
                    break;
                case 4:
                    System.out.println("Deleting customer...");
                    // TODO: Delete logic
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // SERVICE MENU
    private static void showServiceMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------ SERVICE MENU ------");
            System.out.println("1. Add Service");
            System.out.println("2. View Services");
            System.out.println("3. Back to Main Menu");
            System.out.print("Select: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter service name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price per kg: ");
                    double price = sc.nextDouble();
                    // You’ll later connect this to ServiceDataService.addService(name, price)
                    System.out.println("Service added successfully!");
                    break;
                case 2:
                    System.out.println("Listing all services...");
                    // TODO: Display services
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    // ORDER MENU (simplified for now)
    private static void showOrderMenu() {
        System.out.println("\n------ ORDER MENU ------");
        System.out.println("1. Create Order");
        System.out.println("2. View Orders");
        System.out.println("3. Back");
        System.out.print("Select: ");
        int choice = sc.nextInt();
        sc.nextLine();
        // TODO: Implement later
    }

    // REPORT MENU
    private static void showReportMenu() {
        System.out.println("\n------ REPORTS ------");
        System.out.println("1. Daily Summary");
        System.out.println("2. Back");
        System.out.print("Select: ");
        int choice = sc.nextInt();
        sc.nextLine();
    }
}
