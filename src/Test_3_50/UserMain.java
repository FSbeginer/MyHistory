package Test_3_50;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JTable;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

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

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UserMain frame = new UserMain();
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
	public UserMain() {
		addWindowFocusListener(new ThisWindowFocusListener());
		setTitle("\uBA54\uC778");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 766, 452);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("<html><span style = 'font-weight:bold;font-size:13px'>" + uname
				+ "님</span>의 관세 미납 내역이 <font color = red>" + npay + "</font>건이 있습니다.");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl.setBounds(12, 10, 397, 35);
		contentPane.add(jl);

		jl_1 = new JLabel("\uC815\uB82C \uAE30\uC900:");
		jl_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_1.setBounds(576, 20, 70, 25);
		contentPane.add(jl_1);

		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4", "\uACC4\uC0B0 \uBAA9\uB85D",
				"\uBBF8\uACC4\uC0B0 \uBAA9\uB85D", "\uBBF8\uB0A9 \uBAA9\uB85D" }));
		jcb.setBounds(658, 20, 80, 25);
		contentPane.add(jcb);

		jsp = new JScrollPane();
		jsp.setBounds(12, 61, 726, 303);
		contentPane.add(jsp);

		jt = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}

			@Override
			public Class<?> getColumnClass(int column) {
				if (column == 1)
					return Icon.class;
				return super.getColumnClass(column);
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 375, 726, 28);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(1, 0, 5, 0));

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
		dataLoad("");

	}

	ArrayList<Integer> pno = new ArrayList<>();

	private void dataLoad(String s) {
		pno.clear();
		model.setRowCount(0);
		var sql = "select * from purchase p join type t using(tno) join notpay n using(pno) where uno = " + uno + " "
				+ s;
		try (var rs = Connect.res(sql)) {
			int i = 1;
			while (rs.next()) {
				model.addRow(new Object[] { i++, getIcon("./datafiles/종류/" + rs.getInt("tno") + ".jpg", 100, 100),
						rs.getInt("weight") + "kg", rs.getString("percent"), numberFormat(rs.getLong("price")),
						rs.getInt("whether"), numberFormatKorean(rs.getLong("tar")), numberFormat(rs.getLong("vat")) });
				pno.add(rs.getInt("pno"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	DefaultTableModel model = new DefaultTableModel();
	

	private void load() {
		var name = "번호,구매물품,중량,관세율,원가,관세여부,관세,부가세".split(",");
		model = new DefaultTableModel(name, 0);
		jt.setModel(model);
		defaultSet(jt, 1);
		jt.setRowHeight(100);
		jt.getColumnModel().getColumn(0).setMaxWidth(50);
		jt.getColumnModel().getColumn(2).setMaxWidth(50);
		jt.getColumnModel().getColumn(3).setMaxWidth(50);
		jt.getColumnModel().getColumn(5).setMaxWidth(50);
	}

	private class ThisWindowFocusListener implements WindowFocusListener {
		public void windowGainedFocus(WindowEvent e) {
			try {
				npay = notpay(uno);
				jl.setText("<html><span style = 'font-weight:bold;font-size:13px'>" + uname
						+ "님</span>의 관세 미납 내역이 <font color = red>" + npay + "</font>건이 있습니다.");
				jcb.setSelectedIndex(0);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}

		public void windowLostFocus(WindowEvent e) {
		}
	}
	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(jcb.getSelectedIndex()==0)
				dataLoad("");
			else if(jcb.getSelectedIndex()==1)
				dataLoad("and tar != 0");
			else if(jcb.getSelectedIndex()==2)
				dataLoad("and tar = 0");
			else
				dataLoad("and whether = 0");
		}
	}
	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			int row = jt.getSelectedRow();
			if(jt.getValueAt(row, 6).equals("")) {
				jb.setText("관세 계산하기");
				jb.setEnabled(true);
			}
			else if (jt.getValueAt(row, 5).equals(0)) {
				jb.setText("관세 납부하기");
				jb.setEnabled(true);
			}
			else {
				jb.setText("관세 계산하기");
				
				jb.setEnabled(false);
			}
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var row = jt.getSelectedRow();
			var txt = jb.getText();
			if(row==-1&&txt.equals("관세 계산하기")) {
				msgErr("관세를 계산할 목록을 선택해주세요.");
			} else if(row==-1&&txt.equals("관세 납부하기")) {
				msgErr("관세를 납부할 목록을 선택해주세요.");
			}
			else if(txt.equals("관세 계산하기")) {
				showPage(new Calculate(uno, pno.get(row)));
			}else {
				showPage(new Payment(pno.get(jt.getSelectedRow())));
			}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new UpdateInfo());
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Resister());
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Mypage());
		}
	}
}
