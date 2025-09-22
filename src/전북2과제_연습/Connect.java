package 전북2과제_연습;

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
	
	public static PreparedStatement pre(String sql) throws SQLException {
		return con.prepareStatement(sql);
	}
	
	public static void execute(String sql) throws SQLException {
		stmt.execute(sql);
	}
	
	public static ResultSet result(String sql) throws SQLException {
		return pre(sql).executeQuery();
	}
	
	public static void preSet(PreparedStatement pre, Object... objs) throws SQLException {
		int i = 1;
		for (Object object : objs) {
			pre.setObject(i++, object);
		}
	}
}
