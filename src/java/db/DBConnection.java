
package db;
import java.sql.*;

public class DBConnection  {
   
    Connection conn=null;
    public Connection getConnection() throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mywebsite","root","");
      return conn;  
    }
    
}



