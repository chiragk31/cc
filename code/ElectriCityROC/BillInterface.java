package ElectriCityROC;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface BillInterface extends Remote {

    List<String> getBills() throws RemoteException;
}
