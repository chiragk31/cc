package LibraryPgadminEROC;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface BookInterface extends Remote {

    List<String> getBooks() throws RemoteException;
}
