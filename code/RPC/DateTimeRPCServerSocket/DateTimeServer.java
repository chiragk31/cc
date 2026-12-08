import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeServer {

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(6000);
            System.out.println("Server Started...");
            System.out.println("Waiting for Client...");

            Socket socket = server.accept();
            System.out.println("Client Connected");

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            while (true) {

                String request = dis.readUTF();

                if (request.equalsIgnoreCase("exit")) {
                    System.out.println("Client Disconnected");
                    break;
                }

                String result;

                if (request.equalsIgnoreCase("date")) {
                    result = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
                } else if (request.equalsIgnoreCase("time")) {
                    result = new SimpleDateFormat("HH:mm:ss").format(new Date());
                } else {
                    result = "Invalid Request";
                }

                System.out.println("Result : " + result);
                dos.writeUTF(result);
            }

            dis.close();
            dos.close();
            socket.close();
            server.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
