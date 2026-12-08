package RPC.Greet;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Calendar;

public class RPCServerMorning {

    DatagramSocket ds;
    DatagramPacket dp;
    String name, result;

    RPCServerMorning() {
        try {
            ds = new DatagramSocket(2222);
            byte b[] = new byte[1024];

            System.out.println("Server Started...");

            while (true) {
                dp = new DatagramPacket(b, b.length);
                ds.receive(dp);

                name = new String(dp.getData(), 0, dp.getLength());

                if (name.equalsIgnoreCase("q")) {
                    System.exit(0);
                }

                Calendar c = Calendar.getInstance();
                int hour = c.get(Calendar.HOUR_OF_DAY);

                if (hour < 12) {
                    result = "Good Morning " + name;
                } else if (hour < 17) {
                    result = "Good Afternoon " + name;
                } else {
                    result = "Good Evening " + name;
                }

                byte b1[] = result.getBytes();

                DatagramPacket dp1 = new DatagramPacket(
                        b1,
                        b1.length,
                        dp.getAddress(),
                        dp.getPort());

                ds.send(dp1);

                System.out.println("Greeting Sent: " + result);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new RPCServerMorning();
    }
}
