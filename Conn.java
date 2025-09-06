import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            System.out.println("Loading JDBC driver...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded!");
            
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "nehaoulkar@2404");
            System.out.println("Database connected!");
            
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println("Exception during DB connection:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Conn();
        System.out.println(System.getProperty("java.class.path"));

    }
}
