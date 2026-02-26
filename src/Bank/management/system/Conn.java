package Bank.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Conn {
    public Connection connection;
    public  Statement statement;
    public Conn(){

        try {
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/BankSystem","root","1234");
            statement= connection.createStatement();
        }
        catch (Exception e ){
            e.printStackTrace();
        }
    }

    public void submit() {
    }
}
