package LibraryPgadminEROC;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BookServer {

    public static void main(String[] args) {

        try {
            Registry registry = LocateRegistry.createRegistry(1900);

            BookImplementation obj = new BookImplementation();

            registry.rebind("BookService", obj);

            System.out.println("================================");
            System.out.println("RMI SERVER STARTED");
            System.out.println("BookService registered");
            System.out.println("================================");
            System.out.println("Services registered:");

            for (String name : registry.list()) {
                System.out.println(name);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
