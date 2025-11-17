/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrymanagement;

/**
 *
 * @author Admin
 */

public class LaundryOrder {
    private Customer customer;
    private LaundryService service;
    private double weight;
    private double totalCost;
    private String status;

    public LaundryOrder(Customer customer, LaundryService service, double weight) {
        this.customer = customer;
        this.service = service;
        this.weight = weight;
        this.totalCost = service.calculateCost(weight);
        this.status = "Pending";
    }

    public Customer getCustomer() {
        return customer;
    }

    public LaundryService getService() {
        return service;
    }

    public double getWeight() {
        return weight;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String newStatus) {
        this.status = newStatus;
    }

    @Override
    public String toString() {
        return "Order for " + customer.getName() + " - " +
               service.getServiceName() + " - " +
               weight + "kg - ₱" + totalCost + " - " + status;
    }
}
