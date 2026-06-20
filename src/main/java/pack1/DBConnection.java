package pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection
{

public static Connection getConnect()
{

  Connection con=null;

  try
  {

     Class.forName(
     "com.mysql.cj.jdbc.Driver");

     con=
     DriverManager.getConnection(

     "jdbc:mysql://localhost:3306/mediconnect",

     "root",

     "root"

     );

  }

  catch(Exception e)
  {

     System.out.println(e);

  }

  return con;

}

}
