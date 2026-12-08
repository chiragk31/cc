package RMI.TimeDateJDBCRMI;

// To retrieve day, time and date function from server to client. This program
// should display server day, time and date. (Use Concept of JDBC and RMI.
import java.rmi.*;

public interface ServerInterface extends Remote {
    String getDay() throws RemoteException;

    String getDate() throws RemoteException;

    String getTime() throws RemoteException;
}
