import java.io.*;
import java.net.*;

public class CalculatorServer {

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server Started...");
        Socket socket = server.accept();
        System.out.println("Client Connected");

        DataInputStream dis = new DataInputStream(socket.getInputStream());
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

        while (true) {

            String operation = dis.readUTF();

            if (operation.equalsIgnoreCase("exit")) {
                System.out.println("Client Disconnected.");
                break;
            }

            double num1 = dis.readDouble();
            double num2 = dis.readDouble();

            double result = 0;

            if (operation.equalsIgnoreCase("add")) {
                result = num1 + num2;
            } else if (operation.equalsIgnoreCase("sub")) {
                result = num1 - num2;
            } else if (operation.equalsIgnoreCase("mul")) {
                result = num1 * num2;
            } else if (operation.equalsIgnoreCase("div")) {
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    dos.writeUTF("Division by zero not possible");
                    continue;
                }
            } else {
                dos.writeUTF("Invalid Operation");
                continue;
            }

            dos.writeUTF("Result = " + result);
        }

        dis.close();
        dos.close();
        socket.close();
        server.close();
    }
}
