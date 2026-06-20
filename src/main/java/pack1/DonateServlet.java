package pack1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DonateServlet extends HttpServlet
{

    public void doPost(

            HttpServletRequest req,
            HttpServletResponse res)
            throws IOException
    {

        System.out.println("DONATE SERVLET RUNNING");

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();

        String donor =
                req.getParameter("donor");

        String email =
                req.getParameter("email");

        String medicine =
                req.getParameter("medicine");

        String quantity =
                req.getParameter("quantity");

        try
        {

            Connection con =
                    DBConnection.getConnect();

            String q =
                    "insert into donation3(donor,email,medicine,quantity) values(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(q);

            ps.setString(1, donor);
            ps.setString(2, email);
            ps.setString(3, medicine);
            ps.setString(4, quantity);

            int i = ps.executeUpdate();

            if(i > 0)
            {

                EmailUtility.sendMail(

                        email,

                        "Medicine Donation Successful 🎉",

                        "<div style='background:#f5f5f5;"
                        + "padding:30px;"
                        + "font-family:Arial;'>"

                        + "<div style='background:white;"
                        + "padding:25px;"
                        + "border-radius:15px;"
                        + "box-shadow:0 0 10px lightgray;'>"

                        + "<h1 style='color:green;"
                        + "text-align:center;'>"

                        + "Thank You For Donating 😊"

                        + "</h1>"

                        + "<hr>"

                        + "<p style='font-size:18px;'>"

                        + "Dear <b>"

                        + donor

                        + "</b>,"

                        + "</p>"

                        + "<p>"

                        + "Thank you for donating medicine on MediConnect."

                        + "</p>"

                        + "<h3 style='color:#0d6efd;'>"

                        + "Donation Details"

                        + "</h3>"

                        + "<p><b>Medicine :</b> "

                        + medicine

                        + "</p>"

                        + "<p><b>Quantity :</b> "

                        + quantity

                        + "</p>"

                        + "<p style='margin-top:20px;'>"

                        + "Your contribution can help someone in need ❤️"

                        + "</p>"

                        + "<h4 style='color:gray;'>"

                        + "Regards,<br>"
                        + "MediConnect Team"

                        + "</h4>"

                        + "</div>"

                        + "</div>"

                );

                out.println(

                "<html>"

                + "<head>"

                + "<meta charset='UTF-8'>"

                + "<title>Donation Success</title>"

                + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>"

                + "<style>"

                + "body{"

                + "margin:0;"

                + "padding:0;"

                + "background:url(./images/bg.jpg);"

                + "background-size:cover;"

                + "background-position:center;"

                + "background-repeat:no-repeat;"

                + "height:100vh;"

                + "font-family:Arial;"

                + "}"

                + ".overlay{"

                + "width:100%;"

                + "height:100vh;"

                + "background:rgba(0,0,0,0.6);"

                + "display:flex;"

                + "justify-content:center;"

                + "align-items:center;"

                + "}"

                + ".card{"

                + "width:600px;"

                + "padding:40px;"

                + "border-radius:25px;"

                + "background:rgba(255,255,255,0.15);"

                + "backdrop-filter:blur(10px);"

                + "color:white;"

                + "text-align:center;"

                + "box-shadow:0 0 20px rgba(0,0,0,0.5);"

                + "}"

                + "</style>"

                + "</head>"

                + "<body>"

                + "<div class='overlay'>"

                + "<div class='card'>"

                
                		+ "<h1 style='color:#ffffff;"
                		+ "font-weight:bold;"
                		+ "font-size:45px;'>"

                		+ "❤️ Thank You ❤️"

                		+ "</h1>"
                	


                + "<h3 class='mt-4'>Donation Successful</h3>"

                + "<p class='mt-3'><b>Donor :</b> "

                + donor

                + "</p>"

                + "<p><b>Medicine :</b> "

                + medicine

                + "</p>"

                + "<p><b>Quantity :</b> "

                + quantity

                + "</p>"

                + "<div class='mt-4'>"

                + "<a href='dashboard.jsp' class='btn btn-primary me-2'>Dashboard</a>"

                + "<a href='index.html' class='btn btn-dark'>Home</a>"

                + "</div>"

                + "</div>"

                + "</div>"

                + "</body>"

                + "</html>"

                );

            }

            else
            {

                out.println("<h2>Donation Failed</h2>");

            }

        }

        catch(Exception e)
        {

            out.println("<h2>Error Found</h2>");

            e.printStackTrace(out);

        }

    }

}

