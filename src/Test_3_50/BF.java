package Test_3_50;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class BF extends JFrame {
	public static ArrayList<BF> frames = new ArrayList<>();
	public static int cnt = 1;
	public static int uno = 1;
	public static int npay;
	public static String uname;
	public static String uid;
	public static String upw;
	public static String unick;
	
	public BF() {
		this.setIconImage(new ImageIcon("./datafiles/logo.png").getImage());
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				for (int i = 0; i < cnt; i++) {
					frames.remove(frames.size()-1);
				}
				frames.get(frames.size()-1).setVisible(true);
				cnt = 1;
			}
		});
	}
	
	public static void defaultSet(JTable jt, int index) {
		var render = new DefaultTableCellRenderer();
		render.setHorizontalAlignment(SwingConstants.CENTER);
		for (int i = 0; i < jt.getColumnCount(); i++) {
			if(index!=i)
				jt.getColumnModel().getColumn(i).setCellRenderer(render);
		}
		jt.getTableHeader().setReorderingAllowed(false);
		jt.getTableHeader().setResizingAllowed(false);
	}
	
	public static long getLong(String s) {
		if(s.isBlank())
			return 0;
		return Long.parseLong(s.trim());
	}
	
	public static int getTrans(int w) {
		return w > 30 ? 121200 : w > 20 ? 101300: w > 10 ? 73300 : 26500;
	}
	
	public static String numberFormat(long l) {
		if(l==0)
			return "";
		return String.format("%,d", l);
	}
	
	public static String numberFormatKorean(long l) {
		long djr = l / 100000000;
		long aks = l % 100000000 / 10000;
		long dnjs = l % 10000;
		return (djr==0?"":djr+"억")+(aks==0?"":aks+"만")+(dnjs==0?"":dnjs+"원");
	}
	
	public static int notpay(int uno) throws SQLException {
		try (var rs = Connect.res("select count(*) from notpay n join purchase p using(pno) where uno = " + uno + " and whether = 0")) {
			rs.next();
			return rs.getInt(1);
		}
	}
	
	public static void msgErr(String msg) {
		JOptionPane.showMessageDialog(null, msg, "경고", 0);
	}
	
	public static void msgInfo(String msg) {
		JOptionPane.showMessageDialog(null, msg, "정보", 1);
	}
	
	public static void setButton(JPanel jp) {
		for (Component comp : jp.getComponents()) {
			if(comp instanceof JButton) {
				JButton jb = (JButton)comp;
				jb.setBackground(new Color(0, 0, 160));
				jb.setForeground(Color.white);
			}
		}
	}
	
	public void showPage(BF j) {
		frames.add(j);
		j.setLocationRelativeTo(null);
		setVisible(false);
		j.setVisible(true);
	}
	
	public static boolean isEmpty(JTextField... jfFields) {
		for (JTextField jTextField : jfFields) {
			if(jTextField.getText().isBlank()) {
				msgErr("빈칸이 있습니다.");
				return true;
			}
		}
		return false;
	}
	
	public static ImageIcon getIcon(String s) {
		return new ImageIcon(s);
	}
	
	public static ImageIcon getIcon(String s, int w, int h) {
		return new ImageIcon(new ImageIcon(s).getImage().getScaledInstance(w, h, 4));
	}
}
