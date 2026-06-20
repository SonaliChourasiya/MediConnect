package pack1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminServlet extends HttpServlet
{

    public void doGet(
            HttpServletRequest req,
            HttpServletResponse res)
            throws IOException
    {

        res.setContentType("text/html");

        PrintWriter out =
                res.getWriter();

        try
        {

            Connection con =
                    DBConnection.getConnect();

            // TOTAL USERS
            PreparedStatement ps1 =
                    con.prepareStatement(
                    "select count(*) from users2");

            ResultSet rs1 =
                    ps1.executeQuery();

            int users = 0;

            if(rs1.next())
            {
                users = rs1.getInt(1);
            }

            // TOTAL DONATIONS
            PreparedStatement ps2 =
                    con.prepareStatement(
                    "select count(*) from donation3");

            ResultSet rs2 =
                    ps2.executeQuery();

            int donations = 0;

            if(rs2.next())
            {
                donations = rs2.getInt(1);
            }

            // HTML PAGE
            out.println(

            "<html>"

            + "<head>"

            + "<title>Admin Dashboard</title>"

            + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>"

            + "<style>"

            + "body{"

           
            
            		+ "background:url(./images/bg.jpg);"
            	


            + "background-size:cover;"

            + "background-repeat:no-repeat;"

            + "font-family:Arial;"

            + "}"

            + ".overlay{"

            + "background:rgba(0,0,0,0.7);"

            + "min-height:100vh;"

            + "padding:50px;"

            + "}"

          
            		+ ".card{"

            		+ "background:rgba(255,255,255,0.15);"

            		+ "backdrop-filter:blur(10px);"

            		+ "border-radius:25px;"

            		+ "padding:30px;"

            		+ "transition:0.3s;"

            		+ "color:white;"

            		+ "box-shadow:0 0 20px rgba(0,0,0,0.5);"

            		+ "}"
            		

            
            + ".card:hover{"

            + "transform:scale(1.05);"

            + "}"

          
            		+ "h1,h2,h3{color:white;}"
            		


            + "</style>"

            + "</head>"

            + "<body>"

            + "<div class='overlay'>"

            + "<div class='container'>"

            + "<h1 class='text-center mb-5'>⚙ Admin Dashboard</h1>"

            + "<div class='row'>"

            // USERS CARD
            + "<div class='col-md-6'>"

            + "<div class='card shadow text-center'>"

            + "<h2>Total Users</h2>"

            + "<h1 class='text-primary'>"+users+"</h1>"

            + "</div>"

            + "</div>"

            // DONATION CARD
            + "<div class='col-md-6'>"

            + "<div class='card shadow text-center'>"

            + "<h2>Total Donations</h2>"

            + "<h1 class='text-success'>"+donations+"</h1>"

            + "</div>"

            + "</div>"

            + "</div>"

            + "<div class='text-center mt-5'>"

            
            		+ "<a href='dashboard.jsp' "
            		+ "style='background:rgba(255,255,255,0.15);"
            		+ "backdrop-filter:blur(10px);"
            		+ "color:white;"
            		+ "padding:12px 25px;"
            		+ "border-radius:30px;"
            		+ "text-decoration:none;"
            		+ "font-size:20px;"
            		+ "box-shadow:0 0 10px rgba(0,0,0,0.5);'>"

            		+ "Back To Dashboard"

            		+ "</a>"
            		


            + "</div>"

            + "</div>"

            + "</div>"

            + "</body>"

            + "</html>"

            );

        }

        catch(Exception e)
        {

            e.printStackTrace(out);

        }

    }

}