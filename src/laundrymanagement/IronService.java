/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrymanagement;

/**
 *
 * @author Admin
 */
public class IronService extends LaundryService {
    public IronService() {
        super("Iron Only", 20.0);
    }

    @Override
    public double calculateCost(double weight) {
        return weight * pricePerKg;
    }
}
