package RMI.TimeDateJDBCRMI;

import java.rmi.*;
import java.rmi.registry.*;

public class RMIServer {
    public static void main(String args[]) {
        try {
            ServerImplementation obj = new ServerImplementation();

            Registry reg = LocateRegistry.createRegistry(2000);

            reg.rebind("DateTime", obj);

            System.out.println("RMI Server Started...");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
