package Class;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Baglanti {
    static String  connectionString = "jdbc:mysql://localhost:3306/ikincielotomasyonu";
    static String user = "root";
    static String password = "12345";
    public static  Connection BaglantiKur()
    {
             Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // JDBC sürücüsünü yükler
            conn = DriverManager.getConnection(connectionString, user, password);
            System.out.println("Baglanti basarili!");
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC surucusu bulunamadi: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Veritabanina baglanirken hata olustu " + e.getMessage());
        }

        
        return conn;
    }
}
