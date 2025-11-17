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
public class ServiceDataService {
    
    private ArrayList<LaundryService> services = new ArrayList<>();

    public ServiceDataService() {
        // Default services
        services.add(new WashService());
        services.add(new DryCleanService());
        services.add(new IronService());
    }

    public void viewServices() {
        System.out.println("\n=== AVAILABLE SERVICES ===");
        for (int i = 0; i < services.size(); i++) {
            System.out.println((i + 1) + ". " + services.get(i));
        }
    }

    public LaundryService getService(int index) {
        if (index >= 0 && index < services.size()) {
            return services.get(index);
        } else {
            return null;
        }
    }

    public ArrayList<LaundryService> getAllServices() {
        return services;
    }
}
