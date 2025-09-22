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

import javax.swing.JButton;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.CardLayout;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.Dimension;

public class Mypage extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JButton jb;
	private JButton jb_1;
	private JLabel jl_1;
	private JPanel jp;
	private JPanel jp_1;
	private JPanel jp_2;
	private JComboBox jcb;
	private JScrollPane jsp;
	private JLabel jl_2;
	private JTable jt;
	private JLabel jl_3;
	private JComboBox jcb_1;
	private JLabel jl_4;
	private JComboBox jcb_2;
	private JButton jb_2;
	private JScrollPane jsp_1;
	private JTable jt_1;
	private JLabel map;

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
		setBounds(100, 100, 554, 468);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("MYPAGE");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 18));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(203, 10, 146, 32);
		contentPane.add(jl);

		jb = new JButton("\uBC30\uC1A1 \uC870\uD68C");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb.setBounds(266, 45, 245, 31);
		contentPane.add(jb);
		jb.setBorder(null);
		jb.setBackground(new Color(255, 255, 255));

		jb_1 = new JButton("\uB0B4 \uBB3C\uD488");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb_1.setBounds(21, 45, 245, 31);
		contentPane.add(jb_1);
		jb_1.setBorder(new MatteBorder(0, 0, 0, 1, (Color) new Color(0, 0, 0)));
		jb_1.setBackground(new Color(255, 255, 255));

		jl_1 = new JLabel("");
		jl_1.setBorder(new MatteBorder(1, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl_1.setBounds(21, 86, 496, 8);
		contentPane.add(jl_1);

		jp = new JPanel();
		jp.setBounds(21, 95, 496, 324);
		contentPane.add(jp);
		jp.setLayout(new CardLayout(0, 0));

		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp.add(jp_1, "name_16508418182000");
		jp_1.setLayout(null);

		jsp = new JScrollPane();
		jsp.setBounds(0, 43, 496, 250);
		jp_1.add(jsp);

		jt = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}

			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component comp = super.prepareRenderer(renderer, row, column);
				if (target.contains(row))
					comp.setBackground(new Color(255, 155, 155));
				else
					comp.setBackground(Color.white);
				return comp;
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);

		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4" }));
		jcb.setBounds(398, 10, 86, 23);
		jp_1.add(jcb);

		jl_2 = new JLabel("<html>관부가세 미납부: <font color = red>" + npay + "</font>개");
		jl_2.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_2.setBounds(328, 300, 168, 15);
		jp_1.add(jl_2);

		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp.add(jp_2, "name_16515542731400");
		jp_2.setLayout(null);

		jl_3 = new JLabel("\uCD9C\uBC1C\uC9C0");
		jl_3.setBounds(12, 10, 46, 15);
		jp_2.add(jl_3);

		jcb_1 = new JComboBox();
		jcb_1.addActionListener(new Jcb_1ActionListener());
		jcb_1.setBounds(57, 6, 78, 23);
		jp_2.add(jcb_1);

		jl_4 = new JLabel("\uB3C4\uCC29\uC9C0");
		jl_4.setBounds(147, 10, 46, 15);
		jp_2.add(jl_4);

		jcb_2 = new JComboBox();
		jcb_2.setBounds(192, 6, 78, 23);
		jp_2.add(jcb_2);

		jb_2 = new JButton("\uAC80\uC0C9");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb_2.setBounds(282, 6, 65, 23);
		jp_2.add(jb_2);

		jsp_1 = new JScrollPane();
		jsp_1.setBounds(12, 39, 472, 275);
		jp_2.add(jsp_1);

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
				g2.setColor(Color.RED);
				g2.drawImage(plane, fromX-20, fromY-20, 40, 40, this);
				
				g2.setTransform(org);
			}
		};
		map.setPreferredSize(new Dimension(600, 380));
		map.setSize(new Dimension(600, 380));
		map.setBounds(529, 45, 600, 380);
		map.setVisible(false);
		contentPane.add(map);

		page1();
		page2();
		setButton(jp_2);
	}

	ArrayList<String> countryName = new ArrayList<>();
	HashMap<String, Point> points = new HashMap();
	DefaultTableModel model2;

	private void page2() {
		var cname = "no,출발지,도착지,총 금액".split(",");
		model2 = new DefaultTableModel(cname, 0);
		jt_1.getTableHeader().setBackground(Color.white);
		jt_1.setModel(model2);
		jt_1.getColumnModel().getColumn(0).setMaxWidth(80);
		setDefault(jt_1, -1);

		getData();

		countryName.stream().forEach(jcb_1::addItem);
		countryName.stream().filter(s -> !s.equals(jcb_1.getSelectedItem())).forEach(jcb_2::addItem);

		addData2("");
	}

	private void getData() {
		try (var rs = Connect.result("select * from country")) {
			while (rs.next()) {
				String name = rs.getString("name");
				Point point = new Point(rs.getInt("x"), rs.getInt("y"));
				countryName.add(name);
				points.put(name, point);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void addData2(String s) {
		model2.setRowCount(0);
		try (var rs = Connect.result(
				"select * from route r join (select cno, name as `s_name` from country) as s on s.cno = r.start join (select cno, name as `e_name` from country) as e on e.cno = r.end join purchase p using(pno) where uno = "
						+ uno + s + " order by pno")) {
			int i = 1;
			while (rs.next()) {
				model2.addRow(new Object[] { i++, rs.getString("s_name"), rs.getString("e_name"),
						numberFormat(getLong(rs.getString("hap"))) });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	DefaultTableModel model1;
	ArrayList<Integer> target = new ArrayList<>();
	ArrayList<Integer> pno = new ArrayList<>();

	private void page1() {
		var name = "번호,중량,관세율,여부,관세,부가세,배송비,전체".split(",");
		model1 = new DefaultTableModel(name, 0);
		jt.setModel(model1);
		setDefault(jt, -1);
		jt.getTableHeader().setBackground(Color.BLACK);
		jt.getTableHeader().setForeground(Color.white);
		jt.getColumnModel().getColumn(0).setMaxWidth(40);
		jt.getColumnModel().getColumn(1).setMaxWidth(40);
		jt.getColumnModel().getColumn(2).setMaxWidth(40);
		jt.getColumnModel().getColumn(3).setMaxWidth(40);

		try (var rs = Connect.result("select * from type")) {
			while (rs.next())
				jcb.addItem(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}

		addData("");
	}

	private void addData(String s) {
		model1.setRowCount(0);
		target.clear();
		pno.clear();
		try (var rs = Connect.result(
				"select * from purchase p join type t using(tno) join notpay n using(pno) where uno =" + uno + s)) {
			int i = 1;
			while (rs.next()) {
				if (!rs.getBoolean("whether")) {
					target.add(i - 1);
				}
				model1.addRow(new Object[] { i++, rs.getInt("weight"), rs.getString("percent"), rs.getInt("whether"),
						numberFormat(rs.getLong("tar")), numberFormat(rs.getLong("vat")), getTrans(rs.getInt("weight")),
						numberFormat(getLong(rs.getString("hap"))) });
				pno.add(rs.getInt("pno"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			((CardLayout) jp.getLayout()).first(jp);
			map.setVisible(false);
//			timer.stop();
			var size = Mypage.this.getSize();
			Mypage.this.setSize(size.width-680, size.height);
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			((CardLayout) jp.getLayout()).last(jp);
		}
	}

	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			var row = jt.getSelectedRow();
			if (jt.getValueAt(row, 4).equals(""))
				showPage(new Calculate(pno.get(row), uno));
			else
				msgErr("이미 계산한 내역입니다.");
		}
	}

	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (jcb.getSelectedIndex() == 0)
				addData("");
			else
				addData(" and tno = " + jcb.getSelectedIndex());
		}
	}

	private class Jcb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jcb_2.removeAllItems();
			countryName.stream().filter(s -> !s.equals(jcb_1.getSelectedItem())).forEach(jcb_2::addItem);
		}
	}

	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			addData2(" and s_name = '" + jcb_1.getSelectedItem() + "' and e_name = '" + jcb_2.getSelectedItem() + "'");
			if (model2.getRowCount() == 0) {
				msgErr("검색결과가 없습니다.");
				addData2("");
			}
			else
				msgInfo(uname + "님의 내역은 " + model2.getRowCount() + "건 입니다.");
		}
	}

	int ang = 0;
	int fromX, fromY, cx, cy, toX, toY;
	Image plane = getIcon("./datafiles/airplane.png", 40, 40).getImage();
	Timer timer;

	private class Jt_1MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (!map.isVisible()) {
				var size = Mypage.this.getSize();
				Mypage.this.setSize(size.width + 680, size.height);
				map.setVisible(true);
			}
			airplane();
		}

		JLabel ping1 = new JLabel(getIcon("./datafiles/위치.png", 30, 30)),
				ping2 = new JLabel(getIcon("./datafiles/위치.png", 30, 30));

		private void airplane() {
			ang = 0;
			map.add(ping1);
			map.add(ping2);

			var point = points.get(jt_1.getValueAt(jt_1.getSelectedRow(), 1));
			var point2 = points.get(jt_1.getValueAt(jt_1.getSelectedRow(), 2));
			ping1.setLocation(point);
			ping1.setSize(30, 30);
			ping2.setLocation(point2);
			ping2.setSize(30, 30);

			fromX = point.x;
			fromY = point.y;
			toX = point2.x;
			toY = point2.y;
			int mx = (toX + fromX) / 2, my = (toY + fromY) / 2;
			cx = mx - (my - fromY);
			cy = my + (mx - fromX);

			if (timer == null) {
				timer = new Timer(10, new ActionListener() {

					@Override
					public void actionPerformed(ActionEvent e) {
						if (ang >= 90)
							ang = 0;
						else
							ang++;
						map.repaint();
					}

				});
				timer.start();
			}
		}
	}
}
