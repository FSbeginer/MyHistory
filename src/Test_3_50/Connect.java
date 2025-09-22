package Test_3_50;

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
	
	public static void execute(String sql) throws SQLException {
		stmt.execute(sql);
	}
	
	public static PreparedStatement pre(String sql) throws SQLException {
		return con.prepareStatement(sql);
	}
	
	public static void preSet(PreparedStatement pre, Object... objs) throws SQLException {
		int i = 1;
		for (Object object : objs) {
			pre.setObject(i++, object);
		}
	}
	
	public static ResultSet res(String sql) throws SQLException {
		return stmt.executeQuery(sql);
	}
}
