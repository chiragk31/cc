package ElectriCityROC;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BillServer {
    public static void main(String[] args) {
        try {

            // Create RMI Registry on port 1099
            Registry registry = LocateRegistry.createRegistry(2100);

            // Create remote object
            BillImplementation obj = new BillImplementation();

            // Register remote object
            registry.rebind("BillService", obj);

            System.out.println("====================================");
            System.out.println("     ELECTRIC BILL  SERVER");
            System.out.println("====================================");
            System.out.println("BillService registered successfully!");
            System.out.println("Server is ready...");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
