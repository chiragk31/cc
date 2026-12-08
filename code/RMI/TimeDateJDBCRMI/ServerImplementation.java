package RMI.TimeDateJDBCRMI;

import java.rmi.*;
import java.rmi.server.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class ServerImplementation extends UnicastRemoteObject implements ServerInterface {

    public ServerImplementation() throws RemoteException {
        super();
    }

    public String getDay() throws RemoteException {
        return LocalDate.now().getDayOfWeek().toString();
    }

    public String getDate() throws RemoteException {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getTime() throws RemoteException {
        return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }
}
