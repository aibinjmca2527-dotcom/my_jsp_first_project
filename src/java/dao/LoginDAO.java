package dao;
import java.sql.*;

public class LoginDAO {
    Connection conn;
    String username;
    public LoginDAO(Connection conn)
    {
        this.conn=conn;
        
    }
      public boolean LoginUser(String username,String password) throws Exception
    {
        this.username=username;
        boolean status=false;
        String query="select * from users where username=? and password=?";
        PreparedStatement ps=conn.prepareStatement(query);
        ps.setString(1,username);
        ps.setString(2,password);
        ResultSet rs=ps.executeQuery();
        if(rs.next())
        {
            status=true;
        }
       return status;
    }
}
