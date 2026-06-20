package pack1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet
extends HttpServlet
{

public void doPost(
HttpServletRequest req,
HttpServletResponse res)
throws IOException
{

  String name=
  req.getParameter("name");

  String email=
  req.getParameter("email");

  String phone=
  req.getParameter("phone");

  String pass=
  req.getParameter("password");

  try
  {

     Connection con=
     DBConnection.getConnect();

     String check=
     "select * from users2 where email=?";

     PreparedStatement ps1=
     con.prepareStatement(check);

     ps1.setString(1,email);

     ResultSet rs=
     ps1.executeQuery();

     if(rs.next())
     {

        PrintWriter out=
        res.getWriter();

        out.println(

        "<script>alert('User Already Registered');location='login.html';</script>"

        );

     }

     else
     {

        String q=
        "insert into users2(name,email,phone,password) values(?,?,?,?)";

        PreparedStatement ps=
        con.prepareStatement(q);
 
        ps.setString(1,name);
        ps.setString(2,email);
        ps.setString(3,phone);
        ps.setString(4,pass);

        
        System.out.println("Insert Query Running");

        int i = ps.executeUpdate();

        System.out.println(i);
     
        
        		EmailUtility.sendMail(

        		email,

        		"Registration Successful ❤️",

        		"<div style='padding:30px;"
        		+ "font-family:Arial;"
        		+ "background:#f5f5f5;'>"

        		+ "<div style='background:white;"
        		+ "padding:25px;"
        		+ "border-radius:15px;"
        		+ "box-shadow:0 0 10px lightgray;'>"

        		+ "<h1 style='color:green;"
        		+ "text-align:center;'>"

        		+ "Welcome To MediConnect ❤️"

        		+ "</h1>"

        		+ "<hr>"

        		+ "<p style='font-size:18px;'>"

        		+ "Dear User,<br><br>"

        		+ "Your registration has been completed successfully."

        		+ "</p>"

        		+ "<h3 style='color:#0d6efd;'>"

        		+ "Registered Email : "

        		+ email

        		+ "</h3>"

        		+ "<p style='margin-top:20px;'>"

        		+ "Thank You For Using MediConnect."

        		+ "</p>"

        		+ "<h4 style='color:gray;'>"

        		+ "MediConnect Team"

        		+ "</h4>"

        		+ "</div>"

        		+ "</div>"

        		);
        	


        res.sendRedirect(
        "login.html");

     }

  }
  catch(Exception e)
  {

     PrintWriter out=
     res.getWriter();

     out.println(e);

  }


}

}
