package 지방3;



import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;

public class BF extends JFrame {
	public static Connection con;
	public static Statement stmt;
	static {
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost?serverTimezone=UTC", "root", "1234");
			stmt = con.createStatement();
			stmt.execute("use question");
		} catch (SQLException e) {
		}
	}
	public static void execute(String sql) throws SQLException {
		stmt.execute(sql);
	}
	public static PreparedStatement pre(String sql) throws SQLException {
		return con.prepareStatement(sql);
	}
	public static void preSet(PreparedStatement pre, Object...objects) throws SQLException {
		int i = 1;
		for (Object object : objects) {
			pre.setObject(i++, object);
		}
	}
	public static ResultSet res(String sql) throws SQLException {
		return pre(sql).executeQuery();
	}
	public static ArrayList<JFrame> fs = new ArrayList<>();
	public static int cnt = 1, uno = 0;
	public BF() {
		setIconImage(new ImageIcon("./datafiles/icon/logo.png").getImage());
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				try {
					for (int i = 0; i < cnt; i++) {
						fs.remove(fs.size()-1);
					}
					fs.get(fs.size()-1).setVisible(true);;
					cnt=1;
				} catch (Exception e1) {
				}
			}
			@Override
			public void windowActivated(WindowEvent e) {
				update();
			}
		});
	}
	public void update() {
		
	}
	
	public void showPage(JFrame jf) {
		jf.setLocationRelativeTo(null);
		jf.setVisible(true);
		fs.add(jf);
		setVisible(false);
	}
	
	public static void msgInfo(String msg) {
		JOptionPane.showMessageDialog(null, msg,"정보",1);
	}
	public static void msgErr(String msg) {
		JOptionPane.showMessageDialog(null, msg,"경고",0);
	}
	public static int msgCon(String msg) {
		return JOptionPane.showConfirmDialog(null, msg,"질문",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	}
	public static void setGreen(JButton...buttons) {
		for (JButton jb : buttons) {
			jb.setBackground(Color.green.darker());
			jb.setForeground(Color.white);
			jb.setBorder(null);
		}
	}
	public static void setWhites(JButton...buttons) {
		for (JButton jb : buttons) {
			jb.setBackground(Color.white);
			jb.setForeground(Color.black);
			jb.setBorder(new LineBorder(Color.black));
		}
	}
	public static ImageIcon getIcon(String path, int w, int h) {
		return new ImageIcon(new ImageIcon("./datafiles/"+path).getImage().getScaledInstance(w, h, 4));
	}
	public static ImageIcon getIcon(byte[] data, int w, int h) {
		return new ImageIcon(new ImageIcon(data).getImage().getScaledInstance(w, h, 4));
	}
	class mainLogo extends JLabel{
		public mainLogo() {
			setSize(50, 50);
			setLocation(0, 0);
			setIcon(BF.getIcon("icon/logo.png", 50, 50));
			addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					dispose();
				}
			});
		}
	}
	public void addLogo() {
		mainLogo logo = new mainLogo();
		add(logo);
	}
}
