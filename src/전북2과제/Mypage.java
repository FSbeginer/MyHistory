package 전북2과제;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;

public class Mypage extends BaseFrame {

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
	private JTable jt;
	private JLabel jl_2;
	private JLabel jl_3;
	private JComboBox jcb_1;
	private JLabel jl_4;
	private JComboBox jcb_2;
	private JButton jb_2;
	private JScrollPane jsp_1;
	private JTable jt_1;
	private DefaultTableModel model;
	private DefaultTableModel model2;
	List<String> country = new ArrayList<>();
	Map<String, int[]> point = new HashMap();
	List<Integer> dunningRow = new ArrayList<>();
	List<Integer> pno = new ArrayList<>();
	private JLabel jl_5;
	private JLabel ping;
	private JLabel ping2;
	Image plane = getIcon("./datafiles/airplane.png", 30, 30).getImage();
	double cX, cY;
	int fromX, fromY, toX, toY;
	int ang = 0;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public Mypage() {
		addWindowFocusListener(new ThisWindowFocusListener());
		FontUI.SetDefaultFont(new FontUIResource("맑은 고딕", Font.PLAIN, 12));
		setTitle("Mypage");
		setBackground(new Color(255, 255, 255));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 590, 536);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("MYPAGE");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(188, 10, 193, 37);
		contentPane.add(jl);

		jb = new JButton("\uB0B4 \uBB3C\uD488");
		jb.addActionListener(new JbActionListener());
		jb.setBackground(new Color(255, 255, 255));
		jb.setBorder(null);
		jb.setBounds(12, 57, 278, 37);
		contentPane.add(jb);

		jb_1 = new JButton("\uBC30\uC1A1 \uC870\uD68C");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBorder(new MatteBorder(0, 1, 0, 0, (Color) new Color(0, 0, 0)));
		jb_1.setBackground(new Color(255, 255, 255));
		jb_1.setBounds(290, 57, 272, 37);
		contentPane.add(jb_1);

		jl_1 = new JLabel("");
		jl_1.setBorder(new MatteBorder(1, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl_1.setBounds(12, 104, 550, 3);
		contentPane.add(jl_1);

		jp = new JPanel();
		jp.setBounds(12, 117, 550, 370);
		contentPane.add(jp);
		jp.setLayout(new CardLayout(0, 0));

		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp.add(jp_1, "name_45978670813800");
		jp_1.setLayout(null);

		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4" }));
		jcb.setBounds(436, 0, 114, 25);
		jp_1.add(jcb);

		jsp = new JScrollPane();
		jsp.setBounds(0, 34, 550, 305);
		jp_1.add(jsp);

		jt = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}

			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				JComponent comp = (JComponent) super.prepareRenderer(renderer, row, column);
				if (dunningRow.contains(row))
					comp.setBackground(new Color(255, 156, 156));
				else
					comp.setBackground(Color.WHITE);
				return comp;
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);

		jl_2 = new JLabel("\uAD00\uBD80\uAC00\uC138 \uBBF8\uB0A9\uBD80: \uAC1C");
		jl_2.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_2.setBounds(322, 345, 228, 25);
		jp_1.add(jl_2);

		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp.add(jp_2, "name_45983249097800");
		jp_2.setLayout(null);

		jl_3 = new JLabel("\uCD9C\uBC1C\uC9C0 ");
		jl_3.setBounds(0, 4, 57, 15);
		jp_2.add(jl_3);

		jcb_1 = new JComboBox();
		jcb_1.addActionListener(new Jcb_1ActionListener());
		jcb_1.setBounds(56, 0, 82, 23);
		jp_2.add(jcb_1);

		jl_4 = new JLabel("\uB3C4\uCC29\uC9C0");
		jl_4.setBounds(177, 4, 57, 15);
		jp_2.add(jl_4);

		jcb_2 = new JComboBox();
		jcb_2.setBounds(246, 0, 74, 23);
		jp_2.add(jcb_2);

		jb_2 = new JButton("\uAC80\uC0C9");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setBackground(new Color(0, 0, 255));
		jb_2.setForeground(new Color(255, 255, 255));
		jb_2.setBounds(328, 0, 64, 23);
		jp_2.add(jb_2);

		jsp_1 = new JScrollPane();
		jsp_1.setBounds(10, 36, 528, 324);
		jp_2.add(jsp_1);

		jt_1 = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		jt_1.addMouseListener(new Jt_1MouseListener());
		jsp_1.setViewportView(jt_1);

		load();
		DefaultTableSet(jt, Arrays.asList(-1));
		DefaultTableSet(jt_1, Arrays.asList(-1));
		jl_5 = new JLabel(getIcon("./datafiles/map.jpg", 600, 380)) {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D) g;
				AffineTransform original = g2.getTransform();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

				g2.rotate(Math.toRadians(ang), cX, cY);
				g2.rotate(Math.toRadians(-ang), fromX, fromY);
				g2.drawImage(plane, fromX-15, fromY-15, 30, 30, jl_5);
				g2.setTransform(original);
			}
		};
		jl_5.setVisible(false);
		jl_5.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_5.setBounds(597, 68, 600, 380);
		jl_5.setLayout(null);
		contentPane.add(jl_5);

		tableData(false);
		tableData2(false);
		ping = new JLabel(getIcon("./datafiles/위치.png", 30, 30));
		ping2 = new JLabel(getIcon("./datafiles/위치.png", 30, 30));

		Show();
	}

	private void tableData2(boolean option) {
		model2.setRowCount(0);
		try (var rs = Connect.Prepared(
				"SELECT * FROM tariff.route r join (select cno, name as start_name from country) c on start = c.cno join (select cno, name as end_name from country) c2 on end = c2.cno join purchase p using(pno) join user u using(uno) where uno = '"+no+"'"
						+ (option
								? "and start_name = '" + jcb_1.getSelectedItem() + "' and end_name = '"
										+ jcb_2.getSelectedItem() + "'"
								: "")
						+ " order by rno")
				.executeQuery()) {
			int i = 1;
			while (rs.next()) {
				model2.addRow(new Object[] { i, rs.getString("start_name"), rs.getString("end_name"),
						NumberFormat(getLong(rs.getString("hap"))) });
				i++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void tableData(boolean option) {
		model.setRowCount(0);
		dunningRow.clear();
		pno.clear();
		try (var rs = Connect.Prepared(
				"select p.*, t.percent, n.whether from purchase p join user u using(uno) join type t using(tno) join notpay n using(pno) where uno = "
						+ no + (option ? " and t.tno = " + jcb.getSelectedIndex() : ""))
				.executeQuery()) {
			int i = 1;
			while (rs.next()) {
				if (!rs.getBoolean("whether"))
					dunningRow.add(i - 1);
				model.addRow(new Object[] { i, rs.getInt("weight"), rs.getString("percent"), rs.getString("whether"),
						NumberFormat(rs.getLong("tar")), NumberFormat(rs.getLong("vat")),
						NumberFormat(getTransportation(rs.getInt("weight"))),
						NumberFormat(getLong(rs.getString("hap"))) });
				pno.add(rs.getInt("pno"));
				i++;
			}
			jl_2.setText("<html>관부가세 미납부: <font color=red>" + dunningRow.size() + "</font>개</html>");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void load() {
		String[] name = "번호,중량,관세율,여부,관세,부가세,배송비,합계".split(",");
		model = new DefaultTableModel(name, 0);
		jt.setModel(model);

		String[] name2 = "no,출발지,도착지,총 금액".split(",");
		model2 = new DefaultTableModel(name2, 0);
		jt_1.setModel(model2);

		var head = jt.getTableHeader();

		head.setBackground(Color.BLACK);
		head.setBorder(new LineBorder(Color.WHITE));
		head.setForeground(Color.WHITE);

		var head2 = jt_1.getTableHeader();
		head2.setBackground(Color.white);

		for (int i = 0; i < 4; i++) {
			jt.getColumnModel().getColumn(i).setMaxWidth(40);
		}

		jt_1.getColumnModel().getColumn(0).setMaxWidth(70);

		try (var rs = Connect.Prepared("select name from type").executeQuery()) {
			while (rs.next()) {
				jcb.addItem(rs.getString(1));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		try (var rs = Connect.Prepared("select * from country").executeQuery()) {
			while (rs.next()) {
				country.add(rs.getString("name"));
				point.put(rs.getString("name"), new int[] { rs.getInt("x"), rs.getInt("y") });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		addCountry();
	}

	private void addCountry() {
		if (jcb_1.getItemCount() == 0)
			country.stream().forEach(jcb_1::addItem);
		jcb_2.removeAllItems();
		country.stream().filter(x -> !x.equals(jcb_1.getSelectedItem())).forEach(jcb_2::addItem);
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jl_5.setVisible(false);
			Mypage.this.setSize(new Dimension(590, 536));
			((CardLayout) jp.getLayout()).first(jp);
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			((CardLayout) jp.getLayout()).last(jp);
		}
	}

	private class Jcb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			addCountry();
		}
	}

	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (jcb.getSelectedIndex() == 0)
				tableData(false);
			else
				tableData(true);
		}
	}

	private boolean CheckCal(int pno) {
		try (var rs = Connect.Prepared("select * from purchase where pno = " + pno)
				.executeQuery()) {
			rs.next();
			return rs.getString("hap").isBlank()? false : true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (e.getClickCount() == 2) {
				int num = pno.get(jt.getSelectedRow());
				if (CheckCal(num)) {
					msgErr("이미 계산한 내역입니다.");
					return;
				}
				Show(new Calculate(num, no));
			}
		}
	}

	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			tableData2(true);
			if (model2.getRowCount() == 0) {
				msgErr("검색 결과가 없습니다.");
			} else {
				msgInfo(uName + "님의 내역은 " + model2.getRowCount() + "건입니다.");
			}
		}
	}

	private class Jt_1MouseListener extends MouseAdapter {

		private Timer timer;

		@Override
		public void mousePressed(MouseEvent e) {
			var form = Mypage.this;
			int formWidth = 590;
			form.setSize(new Dimension(formWidth + 650, form.getHeight()));
			jl_5.setVisible(true);
			airplain();
		}

		private void airplain() {
			ang = 0;
			ping.setSize(30, 30);
			ping2.setSize(30, 30);

			var locate = point.get(jt_1.getValueAt(jt_1.getSelectedRow(), 1));
			fromX = locate[0];
			fromY = locate[1];
			ping.setLocation(fromX, fromY);

			locate = point.get(jt_1.getValueAt(jt_1.getSelectedRow(), 2));
			toX = locate[0];
			toY = locate[1];
			ping2.setLocation(toX, toY);

			jl_5.add(ping);
			jl_5.add(ping2);

			double mX, mY;
			mX = (fromX+15 + toX) / 2.0;
			mY = (fromY+25 + toY) / 2.0;
			cX = mX - (mY - fromY);
			cY = mY + (mX - fromX);
			if (timer == null) {

				timer = new Timer(10, new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						if (ang >= 90) {
							ang = 0;
						} else {
							jl_5.repaint();
							ang++;
						}
					}
				});
				timer.start();
			}
		}
	}
	private class ThisWindowFocusListener implements WindowFocusListener {
		public void windowGainedFocus(WindowEvent e) {
			jcb.setSelectedIndex(0);
		}
		public void windowLostFocus(WindowEvent e) {
		}
	}
}
