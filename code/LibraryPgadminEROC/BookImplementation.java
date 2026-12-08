package LibraryPgadminEROC;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookImplementation extends UnicastRemoteObject
        implements BookInterface {

    public BookImplementation() throws RemoteException {
        super();
    }

    public List<String> getBooks() throws RemoteException {

        List<String> books = new ArrayList<>();

        String url = "jdbc:postgresql://localhost:5432/library";
        String username = "postgres";
        String password = "password";

        try {

            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Connected to PostgreSQL!");

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT book_id, book_name, book_author FROM book");

            while (rs.next()) {

                int id = rs.getInt("book_id");
                String name = rs.getString("book_name");
                String author = rs.getString("book_author");

                books.add(id + " | " + name + " | " + author);
            }

            System.out.println("Books found: " + books.size());

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {

            System.out.println("DATABASE ERROR:");
            e.printStackTrace();
        }

        return books;
    }
}
