package ÀüºÏ2°úÁ¦;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Connect {
	public static Connection con;
	public static Statement stmt;
	
	static {
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost?serverTimezone=UTC&allowLoadLocalInfile=true", "user", "1234");
			stmt = con.createStatement();
			stmt.execute("use tariff");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	static public PreparedStatement Prepared(String query) throws SQLException {
		return con.prepareStatement(query);
	}
	
	static public void PreparedSet(PreparedStatement pre, Object... parameters) throws SQLException {
		int i = 1;
		for (Object obj : parameters) {
			pre.setObject(i++, obj);
		}
	}
}
