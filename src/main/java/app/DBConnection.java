package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    public static Connection connect() {
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:billing.db");

            Statement stmt = con.createStatement();

            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS bills (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "customerName TEXT," +
                            "productName TEXT," +
                            "price REAL)"
            );

            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}