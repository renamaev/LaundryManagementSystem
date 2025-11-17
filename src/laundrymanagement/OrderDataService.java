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
public class OrderDataService {
    
    private ArrayList<LaundryOrder> orders = new ArrayList<>();

    public void addOrder(LaundryOrder order) {
        orders.add(order);
        System.out.println("🧺 Order created successfully!");
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            System.out.println("\n=== ORDER LIST ===");
            for (int i = 0; i < orders.size(); i++) {
                System.out.println((i + 1) + ". " + orders.get(i));
            }
        }
    }

    public void updateOrderStatus(int index, String newStatus) {
        if (index >= 0 && index < orders.size()) {
            orders.get(index).setStatus(newStatus);
            System.out.println("Order status updated!");
        } else {
            System.out.println("Invalid order index!");
        }
    }

    public void deleteOrder(int index) {
        if (index >= 0 && index < orders.size()) {
            orders.remove(index);
            System.out.println("Order deleted!");
        } else {
            System.out.println("Invalid order index!");
        }
    }
}
