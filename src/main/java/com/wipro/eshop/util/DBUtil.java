package com.wipro.eshop.util;

import java.sql.*;

public class DBUtil {
	public static Connection getDBConnection() {
		 Connection con=null;
		if(con==null) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","admin","admin");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		}
		return con;	
		}
	}


