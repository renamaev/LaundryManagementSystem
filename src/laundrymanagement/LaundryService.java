/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrymanagement;

/**
 *
 * @author Admin
 */
public abstract class LaundryService {
    protected String serviceName;
    protected double pricePerKg;

    public LaundryService(String serviceName, double pricePerKg) {
        this.serviceName = serviceName;
        this.pricePerKg = pricePerKg;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public abstract double calculateCost(double weight);

    @Override
    public String toString() {
        return serviceName + " - ₱" + pricePerKg + " per kg";
    }
}
