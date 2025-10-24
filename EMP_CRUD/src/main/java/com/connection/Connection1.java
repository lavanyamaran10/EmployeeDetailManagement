package com.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection1 {

	static String url ="jdbc:mysql://localhost:3306/employee";
	static String uname ="root";
	static String pwd = "root";
	static Connection con;
    public static Connection requestCon() throws ClassNotFoundException, SQLException {
     
			 Class.forName("com.mysql.cj.jdbc.Driver");
		     con=DriverManager.getConnection(url, uname, pwd);
		
    	     return con;
    }
    	     
}
