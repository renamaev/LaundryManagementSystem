/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundrymanagement;

/**
 *
 * @author Admin
 */
public class WashService extends LaundryService {
    public WashService() {
        super("Wash & Fold", 30.0);
    }

    @Override
    public double calculateCost(double weight) {
        return weight * pricePerKg;
    }
}
