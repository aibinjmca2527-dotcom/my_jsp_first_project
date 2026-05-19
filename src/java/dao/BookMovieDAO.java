
package dao;

import java.sql.*;
import javax.servlet.http.HttpSession;

public class BookMovieDAO  {
    Connection conn;
    public BookMovieDAO(Connection conn)
    {
        this.conn=conn;
    }
    public boolean BookMovie(String movie,String username) throws Exception
    {
       
        boolean status=false;
        String query="insert into movies values (?,?)";
        PreparedStatement ps=conn.prepareStatement(query);
        ps.setString(1,username);
         ps.setString(2,movie);
         int rows=ps.executeUpdate();
         if(rows>0)
         {
             status=true;
         }
         return status;
    }
}


