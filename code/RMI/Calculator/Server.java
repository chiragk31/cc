package RMI.Calculator;

import java.rmi.Naming;

public class Server {

    public static void main(String args[]) {

        try {

            CalculatorImpl obj = new CalculatorImpl();

            Naming.rebind("rmi://localhost:1099/CalculatorService", obj);

            System.out.println("Server Started...");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
