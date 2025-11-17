/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrymanagement;
import java.util.ArrayList;
/**
 *
 * @author Admin
 */
public class CustomerDataService {
    
    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(int id, String name, String contact) {
        customers.add(new Customer(id, name, contact));
        System.out.println("✅ Customer added successfully!");
    }

    public void viewCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            System.out.println("\n=== CUSTOMER LIST ===");
            for (int i = 0; i < customers.size(); i++) {
                System.out.println((i + 1) + ". " + customers.get(i));
            }
        }
    }

    public void updateCustomer(int index, String newName, String newContact) {
        if (index >= 0 && index < customers.size()) {
            Customer c = customers.get(index);
            c.setName(newName);
            c.setContactNumber(newContact);
            System.out.println("Customer updated successfully!");
        } else {
            System.out.println("Invalid customer index!");
        }
    }

    public void deleteCustomer(int index) {
        if (index >= 0 && index < customers.size()) {
            customers.remove(index);
            System.out.println("Customer deleted successfully!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }
}
