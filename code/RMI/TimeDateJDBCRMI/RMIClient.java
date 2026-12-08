package RMI.TimeDateJDBCRMI;

import java.rmi.*;
import java.rmi.registry.*;
import java.util.Scanner;

public class RMIClient {
    public static void main(String args[]) {
        try {
            Registry reg = LocateRegistry.getRegistry("localhost", 2000);

            ServerInterface obj = (ServerInterface) reg.lookup("DateTime");

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n1. Day");
                System.out.println("2. Date");
                System.out.println("3. Time");
                System.out.println("4. Exit");

                System.out.print("Enter Choice : ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        System.out.println("Day : " + obj.getDay());
                        break;

                    case 2:
                        System.out.println("Date : " + obj.getDate());
                        break;

                    case 3:
                        System.out.println("Time : " + obj.getTime());
                        break;

                    case 4:
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
