
package controller;
import dao.UserDAO;
import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet
{
    Connection con;
    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException
    {
        try{
            String username=request.getParameter("name");
            String password=request.getParameter("pass");
            DBConnection dd =new DBConnection();
            this.con = dd.getConnection();
            UserDAO dao=new UserDAO(con);
            boolean status=dao.registerUser(username, password);
            if(status)
                    {
                        
                        response.sendRedirect("user/login.jsp");
                    }
            else{
                response.getWriter().println("failed");
            }
            
        }
        catch(Exception e)
        {
           e.printStackTrace(); 
        }
        }
}
    


