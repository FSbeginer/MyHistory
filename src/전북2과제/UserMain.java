package 전북2과제;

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
import javax.swing.JButton;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;

public class UserMain extends BaseFrame {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JComboBox jcb;
	private JScrollPane jsp;
	private JPanel jp_1;
	private JButton jb;
	private JButton jb_1;
	private JButton jb_2;
	private JButton jb_3;
	private JTable jt;
	private DefaultTableModel model;
	boolean first = true;
	private final String sql = "select * from purchase p join notpay n on p.pno = n.pno join `type` t on p.tno = t.tno where uno = ? ";
	List<Integer> nums = new ArrayList();
	
	/**
	 * Launch the application.
	 */
	/**
	 * Create the frame.
	 */
	public UserMain() {
		addWindowFocusListener(new ThisWindowFocusListener());
		setTitle("\uBA54\uC778");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 730, 454);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel();
		jl.setBounds(0, 21, 339, 32);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uC815\uB82C \uAE30\uC900:");
		jl_1.setBounds(557, 33, 57, 15);
		contentPane.add(jl_1);
		
		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4", "\uACC4\uC0B0 \uBAA9\uB85D", "\uBBF8\uACC4\uC0B0 \uBAA9\uB85D", "\uBBF8\uB0A9 \uBAA9\uB85D"}));
		jcb.setBounds(626, 29, 76, 24);
		contentPane.add(jcb);
		
		jsp = new JScrollPane();
		jsp.setBounds(12, 73, 690, 291);
		contentPane.add(jsp);
		
		jt = new JTable() {
			@Override
			public Class<?> getColumnClass(int column) {
				if(column==1)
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
		
		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp_1.setBounds(12, 379, 690, 26);
		contentPane.add(jp_1);
		jp_1.setLayout(new GridLayout(0, 4, 4, 0));
		
		jb = new JButton("\uAD00\uC138 \uACC4\uC0B0\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setEnabled(false);
		jp_1.add(jb);
		
		jb_1 = new JButton("\uC815\uBCF4 \uC218\uC815");
		jb_1.addActionListener(new Jb_1ActionListener());
		jp_1.add(jb_1);
		
		jb_2 = new JButton("\uBB3C\uD488 \uB4F1\uB85D");
		jb_2.addActionListener(new Jb_2ActionListener());
		jp_1.add(jb_2);
		
		jb_3 = new JButton("Mypage");
		jb_3.addActionListener(new Jb_3ActionListener());
		jp_1.add(jb_3);
		
		String[] columnName = "번호,구매물품,중량,관세율,원가,관세여부,관세,부가세".split(",");
		model = new DefaultTableModel(columnName,0);
		jt.setModel(model);
		DefaultTableSet(jt, Arrays.asList(1));
		
		Show();
		setButton(jp_1);
		Setsize();
		tableSet(sql);
		contentPane.requestFocus();
	}

	private void Setsize() {
		jt.getColumnModel().getColumn(0).setMaxWidth(50);
		jt.getColumnModel().getColumn(2).setMaxWidth(50);
		jt.getColumnModel().getColumn(3).setMaxWidth(50);
		jt.getColumnModel().getColumn(5).setMaxWidth(50);
		jt.setRowHeight(130);
	}

	private void tableSet(String sql) {
		model.setRowCount(0);
		nums.clear();
		int notpay = 0;
		
		try (var pre = Connect.Prepared(sql);){
			Connect.PreparedSet(pre, no);
			
			try(var uInfo = pre.executeQuery()){
				int i = 1;
				while (uInfo.next()) {
					model.addRow(new Object[] {i++, getIcon("./datafiles/종류/"+uInfo.getInt("tno")+".jpg"), uInfo.getInt("weight")+"kg", uInfo.getString("percent"), NumberFormat(uInfo.getInt("price")), uInfo.getInt("whether"), KoreaNumberFormat(uInfo.getInt("tar")), NumberFormat(uInfo.getInt("vat"))});
					if(!uInfo.getBoolean("whether"))
						notpay++;
					nums.add(uInfo.getInt("pno"));
				}
				if(first) {
					jl.setText("<html><span style='font-size:16; font-weight:bold'>"+uName.trim()+"님</span>"+"의 관세 미납 내역이 <font color = red>"+notpay+"</font>건이 있습니다.<html>");
					first = false;
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var mode = jcb.getSelectedItem();
			if(mode == "전체")
				tableSet(sql);
			if(mode == "계산 목록")
				tableSet(sql+"and hap !=0");
			if(mode == "미계산 목록")
				tableSet(sql+"and hap = 0"); 
			if(mode == "미납 목록")
				tableSet(sql + "and whether = 0");
			
			jsp.getVerticalScrollBar().setValue(0);
		}	
	}
	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			try(var pre = Connect.Prepared(sql+"and p.pno = ?")){
				Connect.PreparedSet(pre, no, nums.get(jt.getSelectedRow()));
				try(var rs = pre.executeQuery()){
					rs.next();
					if(rs.getInt("tar")==0) {
						jb.setText("관세 계산하기");
						jb.setEnabled(true);
					} 
					else if(!rs.getBoolean("whether")) {
						jb.setText("관세 납부하기");
						jb.setEnabled(true);
					}
					else {
						jb.setText("관세 계산하기");
						jb.setEnabled(false);
					}
				}
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var mode = jb.getText();
			if(mode == "관세 계산하기") {
				Show(new Calculate(nums.get(jt.getSelectedRow()), no));
			}
			if(mode == "관세 납부하기") {
				Show(new Payment(nums.get(jt.getSelectedRow())));
			}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			Show(new UpdateInfo());
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			Show(new Register());
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			Show(new Mypage());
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
