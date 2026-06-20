package pack1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet
{

public void doPost(
HttpServletRequest req,
HttpServletResponse res)
throws IOException
{

  res.setContentType("text/html");

  PrintWriter out=res.getWriter();

  String email=
  req.getParameter("email");

  String pass=
  req.getParameter("password");

  try
  {

     Connection con=
     DBConnection.getConnect();

     String q=
     "select * from users2 where email=? and password=?";

     PreparedStatement ps=
     con.prepareStatement(q);

     ps.setString(1,email);
     ps.setString(2,pass);

     ResultSet rs=
     ps.executeQuery();

     if(rs.next())
     {

        // SESSION START
        HttpSession session=
        req.getSession();

        session.setAttribute(
        "user",
        email);

        EmailUtility.sendMail(

        email,

        "Login Successful",

        "<h2>Welcome To MediConnect 🎉</h2>"
        + "<p>You have logged in successfully.</p>"

        );

        res.sendRedirect(
        "dashboard.jsp");

     }

     else
     {

        out.println(

        "<html>"
        + "<head>"
        + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>"
        + "</head>"
        + "<body style='background:#f5f5f5;'>"
        + "<div class='container mt-5'>"
        + "<div class='alert alert-danger text-center p-4'>"
        + "<h3>Invalid Email Or Password ❌</h3>"
        + "<a href='login.html' class='btn btn-dark mt-3'>Try Again</a>"
        + "</div>"
        + "</div>"
        + "</body>"
        + "</html>"

        );

     }

  }

  catch(Exception e)
  {

     out.println(e);

  }

}

}

