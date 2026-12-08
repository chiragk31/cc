package RPC.Greet;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class RPCClientMorning {

    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        byte b[] = name.getBytes();

        InetAddress ia = InetAddress.getLocalHost();

        DatagramPacket dp = new DatagramPacket(b, b.length, ia, 2222);
        ds.send(dp);

        byte b1[] = new byte[1024];
        DatagramPacket dp1 = new DatagramPacket(b1, b1.length);

        ds.receive(dp1);

        String msg = new String(dp1.getData(), 0, dp1.getLength());
        System.out.println("Server Reply: " + msg);

        ds.close();
    }
}
