package º¹½À;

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
		}
	}
	
	public static PreparedStatement getPre(String sql) throws SQLException {
		return con.prepareStatement(sql);
	}
	
	public static ResultSet getRes(String sql) throws SQLException{
		return getPre(sql).executeQuery();
	}
	
	public static void execute(String sql) throws SQLException{
		stmt.execute(sql);
	}
}
