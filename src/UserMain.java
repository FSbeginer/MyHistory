import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UserMain extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JComboBox jcb;
	private JScrollPane jsp;
	private JTable jt;
	private JPanel jp;
	private JButton jb;
	private JButton jb_1;
	private JButton jb_2;
	private JButton jb_3;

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
		setBounds(100, 100, 693, 423);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("New label");
		jl.setBounds(12, 10, 377, 31);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uC815\uB82C \uAE30\uC900 :");
		jl_1.setBounds(498, 14, 71, 23);
		contentPane.add(jl_1);
		
		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4", "\uACC4\uC0B0 \uBAA9\uB85D", "\uBBF8\uACC4\uC0B0 \uBAA9\uB85D", "\uBBF8\uB0A9 \uBAA9\uB85D"}));
		jcb.setBounds(581, 14, 84, 27);
		contentPane.add(jcb);
		
		jsp = new JScrollPane();
		jsp.setBounds(12, 51, 653, 284);
		contentPane.add(jsp);
		
		jt = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
			
			@Override
			public Class<?> getColumnClass(int column) {
				if(column == 1)
					return Icon.class;
				return super.getColumnClass(column);
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 345, 653, 29);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(0, 4, 5, 0));
		
		jb = new JButton("\uAD00\uC138 \uACC4\uC0B0\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setEnabled(false);
		jp.add(jb);
		
		jb_1 = new JButton("\uC815\uBCF4 \uC218\uC815");
		jb_1.addActionListener(new Jb_1ActionListener());
		jp.add(jb_1);
		
		jb_2 = new JButton("\uBB3C\uD488 \uB4F1\uB85D");
		jb_2.addActionListener(new Jb_2ActionListener());
		jp.add(jb_2);
		
		jb_3 = new JButton("Mypage");
		jb_3.addActionListener(new Jb_3ActionListener());
		jp.add(jb_3);
		
		setButton(jp);
		setTable();
		setDefault(jt, 1);
		addData("");
	}
	
	ArrayList<Integer> pno = new ArrayList<Integer>();
	
	private void addData(String s) {
		model.setRowCount(0);
		pno.clear();
		try (var rs = Connect.result("select * from purchase p join type t using(tno) join notpay n using(pno) where uno = "+uno+" "+s+" order by pno")) {
			int i = 1;
			while (rs.next()) {
				model.addRow(new Object[] {i++, getIcon("./datafiles/종류/"+rs.getInt("tno")+".jpg", 100, 100), rs.getInt("weight")+"kg", rs.getString("percent"), numberFormat(rs.getLong("price")), rs.getInt("whether"), numberFormatKorean(rs.getLong("tar")), numberFormat(rs.getLong("vat"))});
				pno.add(rs.getInt("pno"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	DefaultTableModel model;

	private void setTable() {
		var name = "번호,구매물품,중량,관세율,원가,관세여부,관세,부가세".split(",");
		model = new DefaultTableModel(name, 0);
		jt.setModel(model);
		jt.setRowHeight(100);
		jt.getColumnModel().getColumn(0).setMaxWidth(40);
		jt.getColumnModel().getColumn(2).setMaxWidth(40);
		jt.getColumnModel().getColumn(3).setMaxWidth(40);
		jt.getColumnModel().getColumn(5).setMaxWidth(40);
	}
	private class ThisWindowFocusListener implements WindowFocusListener {
		public void windowGainedFocus(WindowEvent e) {
			try {
				npay = notpay(uno);
				jl.setText("<html><span style = 'font-weight:bold;font-size:14px'>"+uname+"님</span>의 관세 미납 내역이 <font color = red>"+npay+"</font>건이 있습니다.");
				jcb.setSelectedIndex(0);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
		public void windowLostFocus(WindowEvent e) {
		}
	}
	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			var row = jt.getSelectedRow();
			if(jt.getValueAt(row, 6).equals("")) {
				jb.setText("관세 계산하기");
				jb.setEnabled(true);
			} else if(jt.getValueAt(row, 5).equals(0)) {
				jb.setText("관세 납부하기");
				jb.setEnabled(true);
			} else {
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
			}
			else if(row==-1&&txt.equals("관세 납부하기")) {
				msgErr("관세를 납부할 목록을 선택해주세요.");
			}
			else if(txt.equals("관세 계산하기")) {
				showPage(new Calculate(pno.get(row), uno));
			}
			else {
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
			showPage(new Register());
		}
	}
	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			int index = jcb.getSelectedIndex();
			if(index == 0)
				addData("");
			else if (index == 1)
				addData("and hap != 0");
			else if (index == 2)
				addData("and hap = 0");
			else 
				addData("and whether = 0");
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Mypage());
		}
	}
}
