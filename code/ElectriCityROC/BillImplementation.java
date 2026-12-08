package ElectriCityROC;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillImplementation extends UnicastRemoteObject
        implements BillInterface {

    public BillImplementation() throws RemoteException {
        super();
    }

    public List<String> getBills() throws RemoteException {

        List<String> bills = new ArrayList<>();

        String url = "jdbc:postgresql://localhost:5432/electric_bill";
        String username = "postgres";
        String password = "password";

        try {

            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    url, username, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT consumer_name, bill_due_date, bill_amount FROM bill");

            while (rs.next()) {

                String name = rs.getString("consumer_name");
                String date = rs.getString("bill_due_date");
                int amount = rs.getInt("bill_amount");

                bills.add(name + " | " + date + " | " + amount);
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bills;
    }
}
