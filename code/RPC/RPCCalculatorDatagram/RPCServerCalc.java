import java.io.IOException;
import java.net.*;
import java.util.*;

public class RPCServerCalc {
    DatagramSocket ds;
    DatagramPacket dp;
    String str, methodName, result;
    int val1, val2;

    public RPCServerCalc() {
        try {
            ds = new DatagramSocket(1200);
            byte b[] = new byte[4096];
            while (true) {
                dp = new DatagramPacket(b, b.length);
                ds.receive(dp);
                str = new String(dp.getData(), 0,
                        dp.getLength());
                if (str.equalsIgnoreCase("q")) {
                    System.exit(1);
                } else {
                    StringTokenizer st = new StringTokenizer(str, " ");
                    while (st.hasMoreTokens()) {
                        String token = st.nextToken();
                        methodName = token;
                        val1 = Integer.parseInt(st.nextToken());
                        val2 = Integer.parseInt(st.nextToken());
                    }

                }
                System.out.println(str);
                InetAddress ia = InetAddress.getLocalHost();
                if (methodName.equalsIgnoreCase("add")) {
                    result = "" + add(val1, val2);
                } else if (methodName.equalsIgnoreCase("sub")) {
                    result = "" + sub(val1, val2);
                } else if (methodName.equalsIgnoreCase("mul")) {
                    result = "" + mul(val1, val2);
                } else if (methodName.equalsIgnoreCase("div")) {
                    result = "" + div(val1, val2);
                }
                byte b1[] = result.getBytes();
                DatagramSocket ds1 = new DatagramSocket();
                DatagramPacket dp1 = new DatagramPacket(b1, b1.length, ia, 1300);
                System.out.println("result: " + result + "\n");
                ds1.send(dp1);

            }
        } catch (IOException | NumberFormatException e) {
        }
    }

    private int mul(int val1, int val2) {
        return val1 * val2; // To change body of generated methods, choose Tools | Templates.
    }

    private int div(int val1, int val2) {
        return val1 / val2;
    }

    private int add(int val1, int val2) {
        return val1 + val2;
    }

    private int sub(int val1, int val2) {
        return val1 - val2;
    }

    public static void main(String[] args) {
        RPCServerCalc rpcServerCalc = new RPCServerCalc();
    }
}
