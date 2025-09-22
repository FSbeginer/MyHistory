package 전북2과제;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;




public class BaseFrame extends JFrame {

	public static ArrayList<BaseFrame> frames = new ArrayList<BaseFrame>();
	public static int cnt = 1;
	public static String uName;
	public static String uId;
	public static int no;
	
	public BaseFrame() {
		getContentPane().setBackground(new Color(255, 255, 255));
		this.setIconImage(new ImageIcon("./datafiles/logo.png").getImage());
		this.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				for (int i = 0; i < cnt; i++) {
					frames.remove(frames.size()-1);
				}
				frames.get(frames.size() - 1).setVisible(true);
				cnt = 1;
			}
		});
	}

	public void Show() {
		this.setLocationRelativeTo(null);
		this.setVisible(true);
	}
	public static void Show(BaseFrame j) {
		frames.get(frames.size()-1).setVisible(false);
		frames.add(j);
	}
	
	public static void msgInfo(String msg) {
		JOptionPane.showMessageDialog(null, msg, "정보", JOptionPane.INFORMATION_MESSAGE);
	}
	
	public static void msgErr(String msg) {
		JOptionPane.showMessageDialog(null, msg, "경고", JOptionPane.ERROR_MESSAGE);
	}
	
	public static void setButton(JPanel contentPane) {
		for (Component comp : contentPane.getComponents()) {
			if(comp instanceof JButton) {
				comp.setBackground(new Color(0,  0, 160));
				comp.setForeground(Color.white);
			}
		}
	}
	
	public boolean IsEmptyField(JTextField... jt) {
		for (JTextField txt : jt) {
			if(txt.getText().isEmpty())
				return true;
		}
		return false;
	}
	
	public void DefaultTableSet(JTable jt, List<Integer> exceptions) {
		DefaultTableCellRenderer dtcr = new DefaultTableCellRenderer();
		dtcr.setHorizontalAlignment(SwingConstants.CENTER);
		for (int i = 0; i < jt.getColumnCount(); i++) {
			if(!exceptions.contains(i))
				jt.getColumnModel().getColumn(i).setCellRenderer(dtcr);
		}
		jt.getTableHeader().setReorderingAllowed(false);
		jt.getTableHeader().setResizingAllowed(false);
	}
	
	public String NumberFormat(int n) {
		return n==0? "" : String.format("%,d", n);
	}
	public String NumberFormat(long n) {
		return n==0? "" : String.format("%,d", n);
	}
	
	public long getLong(String s) {
		if(s.isBlank())	 //s.trim().isEmpty()
			return 0;
		return Long.parseLong(s.trim());
	}
	
	public String KoreaNumberFormat(int won) {
		if(won == 0)
			return "";
		int djr = won / 100_000_000;
		int aks = won % 100_000_000 / 10_000;
		int dnjs = won % 10_000;
		return (djr == 0 ? "" : djr+"억")+(aks == 0 ? "":aks+"만")+(dnjs==0?"":dnjs+"원");
	}
	
	public ImageIcon getIcon(String path) {
		return new ImageIcon(Toolkit.getDefaultToolkit().getImage(path));
	}
	public static ImageIcon getIcon(String path, int w, int h) {
		return new ImageIcon(Toolkit.getDefaultToolkit().getImage(path).getScaledInstance(w, h, Image.SCALE_SMOOTH));
	}
	
	public int getTransportation(int weight) {
		int fee = weight > 30 ? 121_200 : weight > 20 ? 101_300 : weight > 10 ? 73_300 : 26_500;
		return fee;
	}
	
}
