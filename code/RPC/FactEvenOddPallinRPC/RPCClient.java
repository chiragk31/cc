package RPC.FactEvenOddPallinRPC;

import java.net.*;
import java.util.Scanner;

public class RPCClient {

    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        Scanner sc = new Scanner(System.in);

        InetAddress ia = InetAddress.getLocalHost();

        while (true) {

            System.out.println("\n1. FACT");
            System.out.println("2. EVENODD");
            System.out.println("3. PALLIN");
            System.out.println("4. EXIT");

            System.out.print("Enter Operation: ");
            String op = sc.next();

            if (op.equalsIgnoreCase("EXIT")) {

                byte b[] = op.getBytes();

                DatagramPacket dp = new DatagramPacket(b, b.length, ia, 2222);
                ds.send(dp);

                break;
            }

            System.out.print("Enter Number: ");
            int num = sc.nextInt();

            String msg = op + " " + num;

            byte b[] = msg.getBytes();

            DatagramPacket dp = new DatagramPacket(b, b.length, ia, 2222);
            ds.send(dp);

            byte b1[] = new byte[1024];

            DatagramPacket dp1 = new DatagramPacket(b1, b1.length);

            ds.receive(dp1);

            String result = new String(dp1.getData(), 0, dp1.getLength());

            System.out.println("Server Reply : " + result);
        }

        ds.close();
        sc.close();
    }
}
