package RPC.FactEvenOddPallinRPC;

import java.net.*;

public class RPCServer {

    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket(2222);

        byte b[] = new byte[1024];

        System.out.println("Server Started...");

        while (true) {

            DatagramPacket dp = new DatagramPacket(b, b.length);
            ds.receive(dp);

            String msg = new String(dp.getData(), 0, dp.getLength());

            if (msg.equalsIgnoreCase("exit"))
                break;

            String data[] = msg.split(" ");

            String operation = data[0];
            int num = Integer.parseInt(data[1]);

            String result = "";

            if (operation.equalsIgnoreCase("FACT")) {

                int fact = 1;

                for (int i = 1; i <= num; i++)
                    fact = fact * i;

                result = "Factorial = " + fact;
            }

            else if (operation.equalsIgnoreCase("EVENODD")) {

                if (num % 2 == 0)
                    result = num + " is Even";
                else
                    result = num + " is Odd";
            }

            else if (operation.equalsIgnoreCase("PALLIN")) {

                int temp = num;
                int rev = 0;

                while (temp > 0) {
                    int rem = temp % 10;
                    rev = rev * 10 + rem;
                    temp = temp / 10;
                }

                if (rev == num)
                    result = num + " is Palindrome";
                else
                    result = num + " is Not Palindrome";
            }

            else {
                result = "Invalid Operation";
            }

            byte b1[] = result.getBytes();

            DatagramPacket dp1 = new DatagramPacket(
                    b1,
                    b1.length,
                    dp.getAddress(),
                    dp.getPort());

            ds.send(dp1);

            System.out.println(result);
        }

        ds.close();
    }
}
