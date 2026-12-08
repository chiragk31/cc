import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CalculatorClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\nOperations:");
            System.out.println("add");
            System.out.println("sub");
            System.out.println("mul");
            System.out.println("div");
            System.out.println("exit");

            System.out.print("Enter Operation: ");
            String operation = sc.next();

            dos.writeUTF(operation);

            if (operation.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter First Number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter Second Number: ");
            double num2 = sc.nextDouble();

            dos.writeDouble(num1);
            dos.writeDouble(num2);

            String result = dis.readUTF();
            System.out.println(result);
        }

        sc.close();
        dis.close();
        dos.close();
        socket.close();
    }
}
