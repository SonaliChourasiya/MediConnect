package pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SearchServlet extends HttpServlet
{

    public void doPost(
            HttpServletRequest req,
            HttpServletResponse res)
            throws IOException
    {

        res.setContentType("text/html");

        PrintWriter out =
                res.getWriter();

        String email =
                req.getParameter("email");

        String med =
                req.getParameter("medicine");
        
        String quantity =
        		req.getParameter("quantity");

        String medicines[] =
        {
            "dolo",
            "crocin",
            "paracetamol",
            "calpol",
            "azee",
            "cetirizine",
            "disprin",
            "pantop",
            "Azithromycin",
            "Amoxicillin",
            "Benadryl",
            "Digene",
            "ibuprofen",
            "ors",
            "digene"
        };

        boolean found = false;

        for(String m : medicines)
        {

            if(m.equalsIgnoreCase(med))
            {

                found = true;

                break;

            }

        }

        if(found)
        {

            EmailUtility.sendMail(

            email,

            "Medicine Available",

            "<div style='padding:20px;font-family:Arial;'>"

            + "<h1 style='color:green;'>Medicine Available</h1>"

            + "<h3>"

            + med

            + "</h3>"
            
            + "<p><b>Quantity :</b> "
             + quantity
              + "</p>"

            + "<p>Your medicine will be delivered within 20 minutes.</p>"

            + "<p>Thank You For Using MediConnect.</p>"

            + "</div>"

            );

            out.println(

            "<html>"

            + "<head>"

            + "<meta charset='UTF-8'>"

            + "<title>Medicine Found</title>"

            + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>"

            + "<style>"

            + "body{"

            + "margin:0;"

            + "padding:0;"

            + "background-image:url(images/bg.jpg);"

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

            + "<h1 style='color:#00ff99;'>Medicine Available</h1>"

            + "<h3 class='mt-4'>"

            + med

            + "</h3>"

            + "<p class='mt-3'>Medicine will be delivered within 20 minutes.</p>"

            + "<p>Email notification has been sent successfully.</p>"

            + "<a href='search.html' class='btn btn-primary mt-3'>Search Again</a>"

            + "<a href='dashboard.jsp' class='btn btn-dark mt-3 ms-2'>Dashboard</a>"

            + "</div>"

            + "</div>"

            + "</body>"

            + "</html>"

            );

        }

        else
        {

            EmailUtility.sendMail(

            email,

            "Medicine Not Available",

            "<div style='padding:20px;font-family:Arial;'>"

            + "<h1 style='color:red;'>Medicine Not Available</h1>"

            + "<h3>"

            + med

            + "</h3>"

            + "<p>Currently this medicine is unavailable.</p>"

            + "<p>Please try again later.</p>"

            + "</div>"

            );

            out.println(

            "<html>"

            + "<head>"

            + "<meta charset='UTF-8'>"

            + "<title>Medicine Not Available</title>"

            + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>"

            + "<style>"

            + "body{"

            + "margin:0;"

            + "padding:0;"

            + "background-image:url(images/bg.jpg);"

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

            + "<h1 style='color:#ff4d4d;'>Medicine Not Available</h1>"

            + "<h3 class='mt-4'>"

            + med

            + "</h3>"

            + "<p class='mt-3'>Please try again later.</p>"

            + "<p>Email notification has been sent successfully.</p>"

            + "<a href='search.html' class='btn btn-primary mt-3'>Search Again</a>"

            + "<a href='dashboard.jsp' class='btn btn-dark mt-3 ms-2'>Dashboard</a>"

            + "</div>"

            + "</div>"

            + "</body>"

            + "</html>"

            );

        }

    }

}

