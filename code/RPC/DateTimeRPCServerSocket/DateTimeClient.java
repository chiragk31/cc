import java.io.*;
import java.net.*;
import java.util.Scanner;

public class DateTimeClient {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 6000);

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            Scanner sc = new Scanner(System.in);

            System.out.println("RPC Client");

            while (true) {

                System.out.println("\nEnter date for current date");
                System.out.println("Enter time for current time");
                System.out.println("Enter exit to stop");

                System.out.print("\nEnter your choice: ");
                String choice = sc.next();

                dos.writeUTF(choice);

                if (choice.equalsIgnoreCase("exit")) {
                    break;
                }

                String result = dis.readUTF();

                System.out.println("Result = " + result);
            }

            sc.close();
            dis.close();
            dos.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
