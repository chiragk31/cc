package StudentROC;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ImplExample implements Hello {

    public List<student> getstudent() throws RemoteException, Exception {
        List<student> list = new ArrayList<student>();

        String JDBC_DRIVER = "org.postgresql.Driver";
        String DB_URL = "jdbc:postgresql://localhost:5432/library";
        String USER = "postgres";
        String PASS = "password";

        Connection conn = null;
        Statement stmt = null;

        Class.forName(JDBC_DRIVER).newInstance();
        // Open a connection
        System.out.println("Connecting to a selected database ... ");
        conn = DriverManager.getConnection(DB_URL, USER, PASS);
        System.out.println("Connected database successfully ... ");
        // Execute a query
        System.out.println("Creating statement ... ");

        stmt = conn.createStatement();
        String sql = "SELECT * FROM student";
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            // Retrieve by column name
            int id = rs.getInt("id");

            String name = rs.getString("name");

            int age = rs.getInt("age");

            // Extract data from result set
            // Setting the values
            student e1 = new student();
            e1.setId(id);
            e1.setName(name);

            e1.setAge(age);
            list.add(e1);
        }
        rs.close();
        return list;
    }

    @Override
    public void printmsg() throws RemoteException {
        // TODO Auto-generated method stub
        System.out.print("hiiiii");

    }

}
