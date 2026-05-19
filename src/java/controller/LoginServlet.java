package controller;

import db.DBConnection;

import dao.LoginDAO;
import java.sql.*;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    Connection conn;
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    try{
        
        
        String username=request.getParameter("name");
        String password=request.getParameter("pass");
        DBConnection dd=new DBConnection();
        conn=dd.getConnection();
        LoginDAO dao =new LoginDAO(conn);
        boolean status=dao.LoginUser(username,password);
        
        if(status)
        {
            HttpSession session=request.getSession();
            session.setAttribute("name",username);
            response.sendRedirect("user/UserDashboard.jsp");
        }
        else{
            response.getWriter().println("login failed");
        }
        
    
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
    }
}
       

