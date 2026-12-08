package StudentROC;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.*;

public class Client {
    private Client() {
    }

    public static void main(String[] args) throws Exception {
        // TODO Auto-generated method stub
        try {
            // Getting the registry
            Registry registry = LocateRegistry.getRegistry("LocalHost", 9000);
            // Looking up the registry for the remote object
            Hello stub = (Hello) registry.lookup("Hello");

            // Calling the remote method using the obtained object
            List<student> list = (List) stub.getstudent();
            for (student s : list) {

                System.out.println("ID:" + s.getId());
                System.out.println("name:" + s.getName());
                System.out.println("age:" + s.getAge());
            }
            // System.out.println(list);
        } catch (Exception e) {
            System.err.println("Client exception:" + e.toString());
            e.printStackTrace();
        }
    }
}