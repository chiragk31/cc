import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;

public class RPCServertime {

    DatagramSocket ds;
    DatagramPacket dp;
    String str, methodName, result;
    int val1, val2;

    RPCServertime() {
        try {
            ds = new DatagramSocket(2222);
            byte b[] = new byte[4096];
            while (true) {
                dp = new DatagramPacket(b, b.length);
                ds.receive(dp);
                str = new String(dp.getData(), 0, dp.getLength());
                if (str.equalsIgnoreCase("q")) {
                    System.exit(1);
                }

                Calendar c = Calendar.getInstance();

                InetAddress ia = InetAddress.getLocalHost();
                if (str.equalsIgnoreCase("date")) {

                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    Date d = c.getTime();
                    result = "" + dateFormat.format(d);

                } else if (str.equalsIgnoreCase("time")) {
                    result = "" + c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.MINUTE) + ":"
                            + c.get(Calendar.SECOND);
                }
                byte b1[] = result.getBytes();
                DatagramSocket ds1 = new DatagramSocket();
                DatagramPacket dp1 = new DatagramPacket(b1, b1.length, ia, 1300);
                System.out.println("result: " + result + "\n");
                ds1.send(dp1);

            }
        } catch (IOException e) {
        }
    }

    public static void main(String[] args) {
        new RPCServertime();
    }
}
