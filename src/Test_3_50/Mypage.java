package Test_3_50;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Point;
import java.awt.RenderingHints;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Hashtable;

import javax.swing.JButton;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.JLayeredPane;
import java.awt.CardLayout;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;

public class Mypage extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JPanel jp;
	private JButton jb;
	private JButton jb_1;
	private JLabel jl_1;
	private JPanel jp_1;
	private JPanel jp_2;
	private JPanel jp_3;
	private JComboBox jcb;
	private JScrollPane jsp;
	private JLabel jl_2;
	private JTable jt;
	ArrayList<Integer> pno = new ArrayList<>();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mypage frame = new Mypage();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Mypage() {
		setTitle("Mypage");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 621, 483);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("MYPAGE");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 17));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(178, 0, 242, 30);
		contentPane.add(jl);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(26, 35, 553, 39);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(0, 2, 0, 0));

		jb = new JButton("\uB0B4 \uBB3C\uD488");
		jb.setBackground(new Color(255, 255, 255));
		jb.addActionListener(new JbActionListener());
		jb.setBorder(new MatteBorder(0, 0, 0, 1, (Color) new Color(0, 0, 0)));
		jp.add(jb);

		jb_1 = new JButton("\uBC30\uC1A1 \uC870\uD68C");
		jb_1.setBackground(new Color(255, 255, 255));
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBorder(null);
		jp.add(jb_1);

		jl_1 = new JLabel("");
		jl_1.setBorder(new MatteBorder(1, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl_1.setBounds(26, 84, 553, 4);
		contentPane.add(jl_1);

		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp_1.setBounds(26, 98, 553, 336);
		contentPane.add(jp_1);
		jp_1.setLayout(new CardLayout(0, 0));

		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp_1.add(jp_2, "name_17891613205700");
		jp_2.setLayout(null);

		jcb = new JComboBox();
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4" }));
		jcb.addActionListener(new JcbActionListener());
		jcb.setBounds(441, 0, 100, 23);
		jp_2.add(jcb);

		jsp = new JScrollPane();
		jsp.setBounds(12, 31, 529, 280);
		jp_2.add(jsp);

		jt = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}

			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component comp = super.prepareRenderer(renderer, row, column);
				if (target.contains(row)) {
					comp.setBackground(new Color(255, 155, 155));
				} else {
					comp.setBackground(Color.white);
				}
				return comp;
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);

		jl_2 = new JLabel("\uAD00\uBD80\uAC00\uC138 \uBBF8\uB0A9\uBD80 : 6\uAC1C");
		jl_2.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_2.setBounds(338, 321, 203, 15);
		jp_2.add(jl_2);

		jp_3 = new JPanel();
		jp_3.setBackground(new Color(255, 255, 255));
		jp_1.add(jp_3, "name_17893895622100");
		jp_3.setLayout(null);

		jl_3 = new JLabel("\uCD9C\uBC1C\uC9C0");
		jl_3.setBounds(12, 10, 89, 23);
		jp_3.add(jl_3);

		jcb_1 = new JComboBox();
		jcb_1.addActionListener(new Jcb_1ActionListener());
		jcb_1.setBounds(80, 10, 89, 23);
		jp_3.add(jcb_1);

		jl_4 = new JLabel("\uB3C4\uCC29\uC9C0");
		jl_4.setBounds(181, 10, 62, 23);
		jp_3.add(jl_4);

		jcb_2 = new JComboBox();
		jcb_2.setBounds(235, 10, 89, 23);
		jp_3.add(jcb_2);

		jb_2 = new JButton("\uAC80\uC0C9");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setBounds(336, 10, 62, 23);
		jb_2.setBackground(new Color(0, 0, 160));
		jb_2.setForeground(Color.white);
		jp_3.add(jb_2);

		jsp_1 = new JScrollPane();
		jsp_1.setBounds(12, 43, 529, 271);
		jp_3.add(jsp_1);

		jt_1 = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		jt_1.addMouseListener(new Jt_1MouseListener());
		jsp_1.setViewportView(jt_1);

		map = new JLabel(getIcon("./datafiles/map.jpg", 600, 380)) {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D) g;
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

				AffineTransform org = g2.getTransform();

				g2.rotate(Math.toRadians(ang), cx, cy);
				g2.rotate(Math.toRadians(-ang), fromX, fromY);
				g2.drawImage(airplane, fromX, fromY, 40, 40, map);
				g2.setTransform(org);
			}
		};
		map.setBorder(new LineBorder(new Color(0, 0, 0)));
		map.setVisible(false);
		map.setBounds(606, 54, 600, 380);

		contentPane.add(map);
		page1();
		page2();
	}

	ArrayList<String> countryName = new ArrayList<>();
	Hashtable<String, Point> points = new Hashtable<>();
	DefaultTableModel model2 = new DefaultTableModel();

	private void page2() {
		var names = "no,출발지,도착지,총 금액".split(",");
		model2 = new DefaultTableModel(names, 0);
		jt_1.setModel(model2);
		defaultSet(jt_1, -1);
		jt_1.getTableHeader().setBackground(Color.white);
		jt_1.getColumnModel().getColumn(0).setMaxWidth(80);
		try (var rs = Connect.res("select * from country")) {
			while (rs.next()) {
				countryName.add(rs.getString("name"));
				Point point = new Point(rs.getInt("x"), rs.getInt("y"));
				points.put(rs.getString("name"), point);
			}

			countryName.stream().forEach(jcb_1::addItem);
//			for (String string : countryName) {
//				if(!jcb_1.getSelectedItem().equals(string))
//					jcb_2.addItem(string);
//			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		dataLoad2("");
	}

	private void dataLoad2(String string) {
		model2.setRowCount(0);
		try (var rs = Connect.res(
				"select * from route r join (select cno, name as s_name from country) as s on r.start = s.cno join (select cno, name as e_name from country) as e on r.end = e.cno join purchase p using(pno) where uno = "
						+ uno + " " + string)) {
			int i = 1;
			while (rs.next()) {
				model2.addRow(new Object[] { i++, rs.getString("s_name"), rs.getString("e_name"),
						numberFormat(getLong(rs.getString("hap"))) });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	DefaultTableModel model1 = new DefaultTableModel();
	ArrayList<Integer> target = new ArrayList<>();
	private JLabel map;
	private JLabel jl_3;
	private JComboBox jcb_1;
	private JLabel jl_4;
	private JComboBox jcb_2;
	private JButton jb_2;
	private JScrollPane jsp_1;
	private JTable jt_1;

	private void page1() {
		var name = "번호,중량,관세율,여부,관세,부가세,배송비,합계".split(",");
		model1 = new DefaultTableModel(name, 0);
		jt.setModel(model1);
		defaultSet(jt, -1);
		jt.getColumnModel().getColumn(0).setMaxWidth(40);
		jt.getColumnModel().getColumn(1).setMaxWidth(40);
		jt.getColumnModel().getColumn(2).setMaxWidth(40);
		jt.getColumnModel().getColumn(3).setMaxWidth(40);
		jt.getTableHeader().setBackground(Color.black);
		jt.getTableHeader().setForeground(Color.white);
		jl_2.setText("<html>관부가세 미납부 : <font color = red>" + npay + "</font>개");
		try (var rs = Connect.res("select * from type")) {
			while (rs.next()) {
				jcb.addItem(rs.getString("name"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		dataLoad("");
	}

	private void dataLoad(String s) {
		model1.setRowCount(0);
		pno.clear();
		target.clear();
		try (var rs = Connect.res(
				"select * from purchase p join type using(tno) join notpay using(pno) where uno = " + uno + " " + s)) {
			int i = 1;
			while (rs.next()) {
				model1.addRow(new Object[] { i++, rs.getInt("weight"), rs.getString("percent"), rs.getInt("whether"),
						numberFormat(rs.getLong("tar")), numberFormat(rs.getLong("vat")),
						numberFormat(getTrans(rs.getInt("weight"))), numberFormat(getLong(rs.getString("hap"))) });
				pno.add(rs.getInt("pno"));
				if (!rs.getBoolean("whether"))
					target.add(i - 2);
			}
			jt.repaint();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (jcb.getSelectedIndex() == 0)
				dataLoad("");
			else
				dataLoad(" and tno = " + jcb.getSelectedIndex());
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			dataLoad("");
			jcb.setSelectedIndex(0);
			if(map.isVisible()) {
				Mypage.this.setSize(Mypage.this.getWidth()-680, Mypage.this.getHeight());
				map.setVisible(false);
			}
			((CardLayout) jp_1.getLayout()).first(jp_1);
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {

			((CardLayout) jp_1.getLayout()).last(jp_1);
		}
	}

	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			var row = jt.getSelectedRow();
			if (jt.getValueAt(row, 4).equals("")) {
				showPage(new Calculate(uno, pno.get(row)));
			} else {
				msgErr("이미 계산한 내역입니다.");
			}
		}
	}

	private class Jcb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jcb_2.removeAllItems();
			countryName.stream().filter(x -> !jcb_1.getSelectedItem().equals(x)).forEach(jcb_2::addItem);
		}
	}

	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			dataLoad2("and s_name = '" + jcb_1.getSelectedItem() + "' and e_name = '" + jcb_2.getSelectedItem() + "'");
			if (model2.getRowCount() == 0) {
				msgErr("검색 결과가 없습니다.");
				dataLoad2("");
			} else {
				msgInfo(uname + "님의 내역은 " + model2.getRowCount() + "건 입니다.");
			}

		}
	}

	private class Jt_1MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (!map.isVisible()) {
				var size = Mypage.this.getSize();
				map.setVisible(true);
				Mypage.this.setSize(size.width + 680, size.height);
			}
			airplane();
		}
	}

	JLabel ping1, ping2;
	Image airplane = getIcon("./datafiles/airplane.png", 40, 40).getImage();
	Timer t;
	int fromX, fromY, cx, cy;
	int ang;

	public void airplane() {
		if (ping1 == null) {
			ping1 = new JLabel(getIcon("./datafiles/위치.png", 30, 30));
			ping1.setSize(30, 30);
			ping2 = new JLabel(getIcon("./datafiles/위치.png", 30, 30));
			ping2.setSize(30, 30);
			map.add(ping1);
			map.add(ping2);
		}
		ang = 0;
		var start = points.get(jt_1.getValueAt(jt_1.getSelectedRow(), 1));
		var end = points.get(jt_1.getValueAt(jt_1.getSelectedRow(), 2));

		ping1.setLocation(start);
		ping2.setLocation(end);

		fromX = start.x;
		fromY = start.y;
		int toX = end.x;
		int toY = end.y;
		int mx = (toX + fromX) / 2, my = (toY + fromY) / 2;
		cx = mx - (my - fromY);
		cy = my + (mx - fromX);

		if (t == null) {

			t = new Timer(10, new ActionListener() {

				@Override
				public void actionPerformed(ActionEvent e) {
					if (ang >= 90)
						ang = 0;
					else
						ang++;
					map.repaint();
				}
			});
			t.start();
		}
	}
}
