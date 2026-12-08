package MutualExclusionTokenRing;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class TokenClient2 {
    static DatagramSocket ds;
    static DatagramPacket dp;
    static BufferedReader br;

    public static void main(String[] args) throws Exception {

        try {

            ds = new DatagramSocket(200);
        } catch (Exception e) {
            e.printStackTrace();
        }
        boolean hasToken = false;
        while (true) {
            if (hasToken == true) {
                System.out.println("Do you want to enter data...(yes/no:)");
                br = new BufferedReader(new InputStreamReader(System.in));
                String str = br.readLine();
                if (str.equalsIgnoreCase("Yes")) {
                    System.out.println("Enter the data");
                    br = new BufferedReader(new InputStreamReader(System.in));
                    String msg = "Client-2 ===>" + br.readLine();
                    byte bf1[] = new byte[1024];
                    bf1 = msg.getBytes();
                    ds.send(new DatagramPacket(bf1, bf1.length, InetAddress.getLocalHost(), 1000));
                    System.out.println("Data Sent");
                } else {
                    String clientmsg = "Token";
                    byte bf1[] = new byte[1024];
                    bf1 = clientmsg.getBytes();
                    ds.send(new DatagramPacket(bf1, bf1.length, InetAddress.getLocalHost(), 100));
                    hasToken = false;

                }
            } else

            {

                try {
                    byte buff[] = new byte[1024];
                    System.out.println("Entering in receiving mode...");
                    ds.receive(dp = new DatagramPacket(buff, buff.length));
                    String clientmsg1 = new String(dp.getData(), 0, dp.getLength());
                    System.out.println("The data is" + clientmsg1);
                    if (clientmsg1.equals("Token"))
                        hasToken = true;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
