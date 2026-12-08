import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
public class RPCClientCalc
{
public RPCClientCalc()
{
try{
InetAddress ia=InetAddress.getLocalHost();
DatagramSocket ds=new DatagramSocket();
DatagramSocket ds1=new DatagramSocket(1300);
System.out.println("\nRPC Client\n");
System.out.println("Enter the method name line add 3 4\n");
System.out.println("Enter the method name line sub 3 4\n");
System.out.println("Enter the method name line mul 3 4\n");
System.out.println("Enter the method name line div 10 2\n");
while(true)
{
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
String str =br.readLine();
byte b[]=str.getBytes();
DatagramPacket dp=new DatagramPacket(b, b.length,ia,1200);
ds.send(dp);
//receiving data
dp=new DatagramPacket(b, b.length);
ds1.receive(dp);
String s=new String(dp.getData(),0,dp.getLength());
System.out.println("\nResult = "+s+"\n");
}
}
catch(IOException e)
{

}
}
public static void main(String[] args)
{ RPCClientCalc rpcClientCalc;
rpcClientCalc = new RPCClientCalc();
}
}
