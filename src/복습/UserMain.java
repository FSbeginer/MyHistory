package 복습;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JTable;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UserMain extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JComboBox jcb;
	private JScrollPane jsp;
	private JPanel jp;
	private JButton jb;
	private JButton jb_1;
	private JButton jb_2;
	private JButton jb_3;
	private JTable jt;
	DefaultTableModel model;
	HashMap<Integer, Boolean> pno = new HashMap();

	public UserMain() {
		addWindowFocusListener(new ThisWindowFocusListener());
		setTitle("\uBA54\uC778");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 738, 434);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("\uAE40\uC9C0\uC5F0\uB2D8");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl.setBounds(12, 21, 342, 24);
		contentPane.add(jl);

		jl_1 = new JLabel("\uC815\uB82C \uAE30\uC900:");
		jl_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_1.setBounds(575, 21, 66, 24);
		contentPane.add(jl_1);

		jcb = new JComboBox();
		jcb.addItemListener(new JcbItemListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4", "\uACC4\uC0B0 \uBAA9\uB85D",
				"\uBBF8\uACC4\uC0B0 \uBAA9\uB85D", "\uBBF8\uB0A9 \uBAA9\uB85D " }));
		jcb.setBounds(644, 22, 66, 23);
		contentPane.add(jcb);

		jsp = new JScrollPane();
		jsp.setBounds(12, 68, 698, 248);
		contentPane.add(jsp);

		jt = new JTable() {
			@Override
			public Class<?> getColumnClass(int column) {
				if (column == 1)
					return ImageIcon.class;
				return super.getColumnClass(column);
			}

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 358, 698, 27);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(0, 4, 5, 0));

		jb = new JButton("\uAD00\uC138 \uACC4\uC0B0\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb.setEnabled(false);
		jp.add(jb);

		jb_1 = new JButton("\uC815\uBCF4 \uC218\uC815");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jp.add(jb_1);

		jb_2 = new JButton("\uBB3C\uD488 \uB4F1\uB85D");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jp.add(jb_2);

		jb_3 = new JButton("Mypage");
		jb_3.addActionListener(new Jb_3ActionListener());
		jb_3.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jp.add(jb_3);

		setButton(jp);
		load();
		defaultTableSet(jt, new ArrayList<>(Arrays.asList(1)));
		notpay();
		dataSet(sql);
		showPage();
	}

	String sql = "select t.tno, p.weight, t.percent, p.price, n.whether, p.tar, p.vat, p.pno from user u join purchase p using(uno) join type t using(tno) join notpay n using(pno) where uno = "
			+ uno;

	ArrayList<Integer> pnolist = new ArrayList<>();

	private void dataSet(String sql) {
		model.setRowCount(0);
		pno.clear();
		pnolist.clear();
		try (var rs = Connect.getRes(sql)) {
			int i = 1;
			while (rs.next()) {
				model.addRow(new Object[] { i++, getIcon("./datafiles/종류/" + rs.getInt(1) + ".jpg", 80, 80),
						rs.getInt(2) + "kg", rs.getString(3), numberFormat(rs.getLong(4)), rs.getInt(5),
						koreannumberFomat(rs.getLong(6)), numberFormat(rs.getLong(7)) });
				pno.put(i - 2, rs.getLong("tar") == 0);
				pnolist.add(rs.getInt("pno"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void notpay() {
		try (var rs = Connect
				.getRes("select count(*) from (select * from notpay n join purchase p using(pno) where uno = " + uno
						+ " and whether = 0 group by pno) s;")) {
			rs.next();
			jl.setText("<html><span style = 'font-weight:bold;font-size:13px'>" + uname
					+ "님</span>의 관세 미납 내역이 <font color=red>" + rs.getInt(1) + "</font>건이 있습니다.");
			npay = rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void load() {
		defaultTableSet(jt, new ArrayList<>(Arrays.asList(1)));
		var cname = "번호,구매물품,중량,관세율,원가,관세여부,관세,부가세".split(",");
		model = new DefaultTableModel(cname, 0);
		jt.setModel(model);
		jt.getColumnModel().getColumn(0).setMaxWidth(40);
		jt.getColumnModel().getColumn(2).setMaxWidth(40);
		jt.getColumnModel().getColumn(3).setMaxWidth(40);
		jt.getColumnModel().getColumn(5).setMaxWidth(40);
		jt.setRowHeight(80);
	}

	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (pno.get(jt.getSelectedRow())) {
				jb.setText("관세 계산하기");
				jb.setEnabled(true);
			} else if ((int) jt.getValueAt(jt.getSelectedRow(), 5) == 0) {
				jb.setText("관세 납부하기");
				jb.setEnabled(true);
			} else {
				jb.setText("관세 계산하기");
				jb.setEnabled(false);
			}

		}
	}

	private class ThisWindowFocusListener implements WindowFocusListener {
		public void windowGainedFocus(WindowEvent e) {
			notpay();
			dataSet(sql);
			jcb.setSelectedIndex(0);
		}

		public void windowLostFocus(WindowEvent e) {
		}
	}

	private class JcbItemListener implements ItemListener {
		public void itemStateChanged(ItemEvent e) {
			if (jcb.getSelectedItem() == "전체") {
				dataSet(sql);
			} else if (jcb.getSelectedItem() == "계산 목록") {
				dataSet(sql + " and hap != 0");
			} else if (jcb.getSelectedItem() == "미계산 목록") {
				dataSet(sql + " and hap = 0");
			} else {
				dataSet(sql + " and whether = 0");
			}
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			int row = jt.getSelectedRow();
			if (jb.getText() == "관세 계산하기" && row == -1) {
				msgErr("관세를 계산할 목록을 선택해주세요.");
			} else if (jb.getText() == "관세 납부하기" && row == -1) {
				msgErr("관세를 납부할 목록을 선택해주세요.");
			} else if (jb.getText() == "관세 계산하기") {
				showPage(new Calculate(pnolist.get(row), uno));
			} else if (jb.getText() == "관세 납부하기") {

			}
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Mypage());
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new UpdateInfo());
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Register());
		}
	}
}
