package RMI.Calculator;

import java.rmi.Naming;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {

            Calculator cal = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter First Number: ");
            int a = sc.nextInt();

            System.out.print("Enter Second Number: ");
            int b = sc.nextInt();

            System.out.println("Addition = " + cal.add(a, b));
            System.out.println("Subtraction = " + cal.sub(a, b));
            System.out.println("Multiplication = " + cal.mul(a, b));
            System.out.println("Division = " + cal.div(a, b));

            sc.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
