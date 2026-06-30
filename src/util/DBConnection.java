package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static String driver = "com.mysql.cj.jdbc.Driver";
	private static String dbUrl = "jdbc:mysql://localhost:3306/database1";
	private static String dbUname = "root";
	private static String dbPwd = "Pass@2004";
	
	public static Connection connect() {
		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(dbUrl, dbUname, dbPwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

}
