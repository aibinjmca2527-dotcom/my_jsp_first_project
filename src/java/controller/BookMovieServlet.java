package controller;
import db.DBConnection;
import dao.BookMovieDAO;
import java.sql.*;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/BookMovieServlet")
public class BookMovieServlet extends HttpServlet{
    Connection conn;

protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException
{
  try{
      
      String movie=request.getParameter("movie");
      HttpSession session=request.getSession();
      String username=(String)session.getAttribute("name");
      DBConnection dd=new DBConnection();
      conn=dd.getConnection();
      BookMovieDAO dao=new BookMovieDAO(conn);
      boolean status=dao.BookMovie(movie,username);
      if(status)
      {
          response.getWriter().println("movie booked");
      }
      else
      {
          response.getWriter().println("failed");
      }
  }
catch(Exception e)
{
    e.printStackTrace();
}
}
}