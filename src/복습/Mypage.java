package 복습;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.CardLayout;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;
import javax.swing.border.LineBorder;

public class Mypage extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JPanel jp;
	private JButton jb;
	private JButton jb_1;
	private JPanel jp_1;
	private JPanel jp_2;
	private JPanel jp_3;
	private JComboBox jcb;
	private JScrollPane jsp;
	private JTable jt;
	private JLabel jl_1;
	ArrayList<Integer> npayList = new ArrayList<>();
	DefaultTableModel model, model2;
	private JLabel jl_2;
	private JComboBox jcb_1;
	private JComboBox jcb_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JButton jb_2;
	private JScrollPane jsp_1;
	private JTable jt_1;
	Map<String, int[]> point = new HashMap<String, int[]>();
	ArrayList<String> cname = new ArrayList<>();
	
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
		addWindowFocusListener(new ThisWindowFocusListener());
		setTitle("Mypage");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 588, 500);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("MYPAGE");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 17));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 584, 39);
		contentPane.add(jl);
		
		jp = new JPanel();
		jp.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(32, 36, 505, 39);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(0, 2, 0, 0));
		
		jb = new JButton("\uB0B4 \uBB3C\uD488");
		jb.addActionListener(new JbActionListener());
		jb.setBackground(new Color(255, 255, 255));
		jb.setBorder(new MatteBorder(0, 0, 0, 1, (Color) new Color(0, 0, 0)));
		jp.add(jb);
		
		jb_1 = new JButton("\uBC30\uC1A1 \uC870\uD68C");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBackground(new Color(255, 255, 255));
		jb_1.setBorder(null);
		jp.add(jb_1);
		
		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp_1.setBounds(32, 85, 505, 366);
		contentPane.add(jp_1);
		jp_1.setLayout(new CardLayout(0, 0));
		
		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp_1.add(jp_2, "name_42980228974200");
		jp_2.setLayout(null);
		
		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4"}));
		jcb.setBounds(420, 10, 85, 23);
		jp_2.add(jcb);
		
		jsp = new JScrollPane();
		jsp.setBounds(0, 43, 505, 296);
		jp_2.add(jsp);
		
		jt = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
			@Override
			public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
				Component comp = super.prepareRenderer(renderer, row, column);

				if(npayList.contains(row))
					comp.setBackground(new Color(255, 155, 155));
				else
					comp.setBackground(Color.WHITE);
				return super.prepareRenderer(renderer, row, column);
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);
		
		jl_1 = new JLabel("<html>관부가세 미납부 : <font color = red>"+npay+"</font>개");
		jl_1.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_1.setBounds(369, 341, 136, 15);
		jp_2.add(jl_1);
		
		jp_3 = new JPanel();
		jp_3.setBackground(new Color(255, 255, 255));
		jp_1.add(jp_3, "name_42999157784800");
		jp_3.setLayout(null);
		
		jcb_1 = new JComboBox();
		jcb_1.addActionListener(new Jcb_1ActionListener());
		jcb_1.setBounds(55, 10, 83, 23);
		jp_3.add(jcb_1);
		
		jcb_2 = new JComboBox();
		jcb_2.setBounds(207, 10, 83, 23);
		jp_3.add(jcb_2);
		
		jl_3 = new JLabel("\uCD9C\uBC1C\uC9C0");
		jl_3.setBounds(12, 14, 57, 15);
		jp_3.add(jl_3);
		
		jl_4 = new JLabel("\uB3C4\uCC29\uC9C0");
		jl_4.setBounds(150, 14, 57, 15);
		jp_3.add(jl_4);
		
		jb_2 = new JButton("\uAC80\uC0C9");
		jb_2.setBounds(298, 10, 63, 23);
		jp_3.add(jb_2);
		
		jsp_1 = new JScrollPane();
		jsp_1.setBounds(12, 48, 481, 308);
		jp_3.add(jsp_1);
		
		jt_1 = new JTable() {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		jsp_1.setViewportView(jt_1);
		
		defaultTableSet(jt, new ArrayList<>());
		defaultTableSet(jt_1, new ArrayList<>());
		
		jl_2 = new JLabel(getIcon("./datafiles/map.jpg",600,380));
		jl_2.setVisible(false);
		jl_2.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_2.setBounds(549, 49, 600, 380);
		contentPane.add(jl_2);
		setting();
		dataSet(false);
		dataSet2("");
		setButton(jp_3);
	}

	private void dataSet2(String s) {
		model2.setRowCount(0);
		try (var rs = Connect.getRes("select * from route r join purchase p using(pno) join (select cno,name as start_country from country) s on r.start = s.cno join (select cno,name as end_country from country) e on r.end = e.cno where uno = "+uno+" order by rno "+s)) {
			int i = 1;
			while (rs.next()) {
				model2.addRow(new Object[] {i, rs.getString("start_country"), rs.getString("end_country"), numberFormat(getLong(rs.getString("hap")))});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	ArrayList<Integer> pnoList = new ArrayList<>();
	
	private void dataSet(boolean option) {
		model.setRowCount(0);
		npayList.clear();
		try (var rs = Connect.getRes("select * from purchase p join type t using(tno) join notpay n using(pno) where uno = "+uno+(option? " and tno = "+jcb.getSelectedIndex():" ")+" order by pno;")) {
			int i = 1;
			while(rs.next()) {
				model.addRow(new Object[] {i++, rs.getInt("weight"), rs.getString("percent"), rs.getInt("whether"), numberFormat(rs.getLong("tar")), numberFormat(rs.getLong("vat")), getTransfee(rs.getInt("weight")), numberFormat(getLong(rs.getString("hap")))});
				if(!rs.getBoolean("whether")) {
					npayList.add(i-2);
				}
				pnoList.add(rs.getInt("pno"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	
	
	private void setting() {
		var str = "번호,중량,관세율,여부,관세,부가세,배송비,합계".split(",");
		model = new DefaultTableModel(str, 0);
		var head = jt.getTableHeader();
		head.setBackground(Color.BLACK);
		head.setForeground(Color.white);
		jt.setModel(model);
		jt.getColumnModel().getColumn(0).setMaxWidth(30);
		jt.getColumnModel().getColumn(1).setMaxWidth(30);
		jt.getColumnModel().getColumn(2).setMaxWidth(30);
		jt.getColumnModel().getColumn(3).setMaxWidth(30);
		try (var rs = Connect.getRes("select * from country")) {
			while(rs.next())
				cname.add(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		var str2 = "no,출발지,도착지,총 금액".split(",");
		model2 = new DefaultTableModel(str2, 0);
		cname.stream().forEach(jcb_1::addItem);
		addItems();
		jt_1.getTableHeader().setBackground(Color.white);
		jt_1.setModel(model2);
	}
	
	private void addItems() {
		jcb_2.removeAllItems();
		cname.stream().filter(x-> jcb_1.getSelectedItem()!=x).forEach(jcb_2::addItem);
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			((CardLayout)jp_1.getLayout()).first(jp_1);
			jl_2.setVisible(false);
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			((CardLayout)jp_1.getLayout()).last(jp_1);
		}
	}
	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(jcb.getSelectedIndex()==1)
				dataSet(false);
			else
				dataSet(true);
		}
	}
	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==2) {
				var row = jt.getSelectedRow();
				var value = jt.getValueAt(row, 4);
				if(value.toString().isBlank())
					showPage(new Calculate(pnoList.get(row), uno));
				else
					msgErr("이미 계산한 내용입니다.");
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
	private class Jcb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			addItems();
		}
	}
}
