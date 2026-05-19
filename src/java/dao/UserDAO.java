
package dao;
import java.sql.*;
public class UserDAO {
    Connection conn;
    public UserDAO(Connection conn)
    {
        this.conn=conn;
    }
    public boolean registerUser(String username,String password) throws Exception
    {
        boolean status=false;
        String query="insert into users values(?,?)";
        PreparedStatement ps=conn.prepareStatement(query);
        ps.setString(1,username);
        ps.setString(2,password);
        int rows=ps.executeUpdate();
        if(rows>0)
        {
            status=true;
        }
        
        return status;
    }
    
    
    
}
