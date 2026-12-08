package LibraryPgadminEROC;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class BookClient {

    public static void main(String[] args) {

        try {

            Registry registry = LocateRegistry.getRegistry("127.0.0.1", 1900);

            System.out.println("Connecting to RMI Server...");
            System.out.println("Connected to Registry.");

            // Show everything registered
            String[] services = registry.list();

            System.out.println("Available services:");

            for (String service : services) {
                System.out.println(service);
            }

            BookInterface obj = (BookInterface) registry.lookup("BookService");

            List<String> books = obj.getBooks();

            System.out.println();
            System.out.println("===== LIBRARY BOOK INFORMATION =====");
            System.out.println("Book ID | Book Name | Author");
            System.out.println("------------------------------------------");

            for (String book : books) {
                System.out.println(book);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
