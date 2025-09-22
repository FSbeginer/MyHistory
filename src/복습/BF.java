package 복습;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Stack;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class BF extends JFrame {
	public static ArrayList<BF> frames = new ArrayList<>();
//	public static Stack<BF> frames = new Stack<>();
	public static int cnt = 1;
	
	public static int uno = 1;
	public static String uid;
	public static String upw;
	public static String unick;
	public static String uname;
	public static int npay;
	
	public BF() {
		setIconImage(new ImageIcon("./datafiles/logo.png").getImage());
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
	
	public static ImageIcon getIcon(String path) {
		return new ImageIcon(new ImageIcon(path).getImage());
	}
	
	public static ImageIcon getIcon(String path, int w, int h) {
		return new ImageIcon(new ImageIcon(path).getImage().getScaledInstance(w, h, 4));
	}

	public static void msgInfo(String msg) {
		JOptionPane.showMessageDialog(null, msg, "정보", 1);
	}
	
	public static void msgErr(String msg) {
		JOptionPane.showMessageDialog(null, msg, "경고", 0);
	}
	
	public static void setButton(JPanel panel) {
		for (Component comp : panel.getComponents()) {
			if(comp instanceof JButton) {
				var jb = (JButton) comp;
				jb.setBackground(new Color(0, 0, 160));
				jb.setForeground(Color.white);
			}
		}
	}
	
	public static void defaultTableSet(JTable jt, ArrayList<Integer> list) {
		DefaultTableCellRenderer render = new DefaultTableCellRenderer();
		render.setHorizontalAlignment(SwingConstants.CENTER);
		jt.getTableHeader().setReorderingAllowed(false);
		jt.getTableHeader().setResizingAllowed(false);
		for (int i = 0; i < jt.getColumnCount(); i++) {
			if(!list.contains(i)) {
				jt.getColumnModel().getColumn(i).setCellRenderer(render);
			}
		}
	}
	
	public static boolean isEmptyField(JTextField... jtfs) {
		for (JTextField jtf : jtfs) {
			if(jtf.getText().isBlank()) {
				msgErr("빈칸이 있습니다.");
				return true;
			}
		}
		return false;
	}
	
	public static int getTransfee(int w) {
		return w>30? 121200 : w > 20 ? 101300 : w > 10 ? 73300:26500;
	}
	
	public static long getLong(String s) {
		if(s.isBlank())
			return 0;
		return Long.parseLong(s.trim());
	}
	
	public static String numberFormat(long n) {
		if(n == 0)
			return "";
		return String.format("%,d", n);
	}
	
	public static String koreannumberFomat(long n) {
		long djr = n / 100000000;
		long aks = n % 100000000 / 10000;
		long dnjs = n % 10000;
		return (djr==0? "":djr +"억")+(aks == 0? "" : aks + "만")+(dnjs==0? "":dnjs+"원");
	}
	public void showPage() {
		setLocationRelativeTo(null);
		setVisible(true);
	}
	public void showPage(BF frame) {
		frames.add(frame);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		setVisible(false);
	}
}
