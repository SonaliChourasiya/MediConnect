package pack1;

import java.util.Properties;


import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.Authenticator;

import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailUtility {

    public static void sendMail(
            String to,
            String subject,
            String msg)
    {

        final String from =
                "sonalichourasiya170805@gmail.com";

        final String password =
                "qpie qpho olpi pwyf";

        Properties p = new Properties();

        p.put("mail.smtp.host", "smtp.gmail.com");

        p.put("mail.smtp.port", "587");

        p.put("mail.smtp.auth", "true");

        p.put("mail.smtp.starttls.enable", "true");

        p.put("mail.smtp.ssl.protocols", "TLSv1.2");

        p.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        try
        {

            Session s = Session.getInstance(
                    p,

                    new Authenticator()
                    {

                        protected PasswordAuthentication
                        getPasswordAuthentication()
                        {

                            return new PasswordAuthentication(
                                    from,
                                    password.replace(" ", "")
                            );
                        }
                    });

            MimeMessage m =
                    new MimeMessage(s);
 
            m.setFrom(
                    new InternetAddress(from));

            m.addRecipient(
                    Message.RecipientType.TO,

                    new InternetAddress(to));

            m.setSubject(subject);

           
            		m.setContent(msg,"text/html; charset=UTF-8");

            Transport.send(m);
            

            System.out.println("MAIL SENT SUCCESSFULLY");

        }

        catch(Exception e)
        {
            System.out.println("MAIL ERROR");
            e.printStackTrace();
        }
    }
}