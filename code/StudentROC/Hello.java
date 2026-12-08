package StudentROC;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Hello extends Remote {
    public List<student> getstudent() throws RemoteException, Exception;

    public void printmsg() throws RemoteException;
}
