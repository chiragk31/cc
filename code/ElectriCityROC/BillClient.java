package ElectriCityROC;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class BillClient {

    public static void main(String[] args) {

        try {

            System.out.println("Connecting to RMI Server...");

            // Connect to RMI Registry
            Registry registry = LocateRegistry.getRegistry(
                    "127.0.0.1",
                    2100);

            System.out.println("Connected to Registry.");

            // Display available services
            System.out.println("Available services:");

            String[] services = registry.list();

            for (String service : services) {
                System.out.println(service);
            }

            // Lookup remote object
            BillInterface billService = (BillInterface) registry.lookup("BillService");

            // Call remote method
            List<String> bills = billService.getBills();

            System.out.println();
            System.out.println("===== ELECTRIC BILL INFORMATION =====");
            System.out.println(
                    "Consumer Name | Due Date | Bill Amount");
            System.out.println(
                    "------------------------------------------");

            // Display results
            for (String bill : bills) {
                System.out.println(bill);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
