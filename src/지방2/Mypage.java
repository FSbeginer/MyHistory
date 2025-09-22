package 지방2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JMenuItem;

import java.awt.Font;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.CardLayout;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class Mypage extends BF {

	private JPanel contentPane;
	JPanel jp;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JLabel jl_5;
	JPanel jp_Card;
	JPanel jp_1;
	JPanel jp_2;
	JPanel jp_3;
	JLabel jl_6;
	JLabel jl_7;
	JLabel jl_8;
	JLabel jl_9;
	JLabel jl_10;
	JLabel jl_11;
	JLabel jl_12;
	JTextField jtf;
	JTextField jtf_1;
	JTextField jtf_2;
	JTextField jtf_3;
	JTextField jtf_4;
	JTextField jtf_5;
	JTextField jtf_6;
	JButton jb;
	JButton jb_1;
	JButton jb_2;
	JLabel jl_13;
	JLabel jl_14;
	JLabel jl_15;
	JTextField jtf_7;
	JLabel jl_16;
	JComboBox comboBox;
	JLabel jl_17;
	JComboBox comboBox_1;
	JButton jb_3;
	JScrollPane jsp;
	JTable jt;
	JButton jb_4;
	JScrollPane jsp_1;
	JTable jt_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mypage frame = new Mypage(0);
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
	public Mypage(int idx) {
		setTitle("\uB9C8\uC774\uD398\uC774\uC9C0");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 792, 481);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jp = new JPanel();
		jp.setLayout(null);
		jp.setBackground(Color.WHITE);
		jp.setBounds(12, 10, 148, 43);
		contentPane.add(jp);
		
		jl = new JLabel("");
		jl.setBounds(0, 0, 45, 43);
		jp.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setBounds(57, 0, 91, 22);
		jp.add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setBounds(57, 21, 91, 22);
		jp.add(jl_2);
		
		jl_3 = new JLabel("\uC815\uBCF4\uC218\uC815");
		jl_3.addMouseListener(new Jl_3MouseListener());
		jl_3.setHorizontalAlignment(SwingConstants.CENTER);
		jl_3.setFont(new Font("맑은 고딕", Font.BOLD, 22));
		jl_3.setBounds(12, 63, 148, 50);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uAD6C\uB9E4 \uBAA9\uB85D");
		jl_4.addMouseListener(new Jl_4MouseListener());
		jl_4.setHorizontalAlignment(SwingConstants.CENTER);
		jl_4.setFont(new Font("맑은 고딕", Font.BOLD, 22));
		jl_4.setBounds(12, 123, 148, 50);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("\uC7A5\uBC14\uAD6C\uB2C8");
		jl_5.addMouseListener(new Jl_5MouseListener());
		jl_5.setHorizontalAlignment(SwingConstants.CENTER);
		jl_5.setFont(new Font("맑은 고딕", Font.BOLD, 22));
		jl_5.setBounds(12, 183, 148, 50);
		contentPane.add(jl_5);
		
		jp_Card = new JPanel();
		jp_Card.setBounds(172, 22, 592, 397);
		contentPane.add(jp_Card);
		jp_Card.setLayout(new CardLayout(0, 0));
		
		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp_Card.add(jp_1, "fir");
		jp_1.setLayout(null);
		
		jl_6 = new JLabel("");
		jl_6.setFont(new Font("굴림", Font.BOLD, 12));
		jl_6.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_6.setBounds(12, 41, 235, 288);
		jp_1.add(jl_6);
		
		jl_7 = new JLabel("\uC774\uB984");
		jl_7.setFont(new Font("굴림", Font.BOLD, 12));
		jl_7.setBounds(259, 40, 83, 30);
		jp_1.add(jl_7);
		
		jl_8 = new JLabel("\uC544\uC774\uB514");
		jl_8.setFont(new Font("굴림", Font.BOLD, 12));
		jl_8.setBounds(259, 91, 83, 30);
		jp_1.add(jl_8);
		
		jl_9 = new JLabel("\uBE44\uBC00\uBC88\uD638");
		jl_9.setFont(new Font("굴림", Font.BOLD, 12));
		jl_9.setBounds(259, 140, 83, 30);
		jp_1.add(jl_9);
		
		jl_10 = new JLabel("\uBCF4\uC720 \uB3C8");
		jl_10.setFont(new Font("굴림", Font.BOLD, 12));
		jl_10.setBounds(259, 190, 83, 30);
		jp_1.add(jl_10);
		
		jl_11 = new JLabel("\uC0DD\uB144\uC6D4\uC77C");
		jl_11.setFont(new Font("굴림", Font.BOLD, 12));
		jl_11.setBounds(259, 243, 83, 30);
		jp_1.add(jl_11);
		
		jl_12 = new JLabel("\uC774\uBBF8\uC9C0");
		jl_12.setFont(new Font("굴림", Font.BOLD, 12));
		jl_12.setBounds(259, 299, 83, 30);
		jp_1.add(jl_12);
		
		jtf = new JTextField();
		jtf.setBounds(314, 41, 217, 30);
		jp_1.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.setEditable(false);
		jtf_1.setColumns(10);
		jtf_1.setBounds(314, 92, 217, 30);
		jp_1.add(jtf_1);
		
		jtf_2 = new JTextField();
		jtf_2.setColumns(10);
		jtf_2.setBounds(314, 141, 217, 30);
		jp_1.add(jtf_2);
		
		jtf_3 = new JTextField();
		jtf_3.setEditable(false);
		jtf_3.setColumns(10);
		jtf_3.setBounds(314, 191, 148, 30);
		jp_1.add(jtf_3);
		
		jtf_4 = new JTextField();
		jtf_4.setColumns(10);
		jtf_4.setBounds(314, 244, 73, 30);
		jp_1.add(jtf_4);
		
		jtf_5 = new JTextField();
		jtf_5.setColumns(10);
		jtf_5.setBounds(413, 244, 73, 30);
		jp_1.add(jtf_5);
		
		jtf_6 = new JTextField();
		jtf_6.setColumns(10);
		jtf_6.setBounds(507, 244, 73, 30);
		jp_1.add(jtf_6);
		
		jb = new JButton("\uCDA9\uC804\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(474, 190, 109, 30);
		jp_1.add(jb);
		
		jb_1 = new JButton("\uC774\uBBF8\uC9C0 \uBC14\uAFB8\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(314, 299, 148, 30);
		jp_1.add(jb_1);
		
		jb_2 = new JButton("\uC800\uC7A5\uD558\uAE30");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setBounds(471, 357, 109, 30);
		jp_1.add(jb_2);
		
		jl_13 = new JLabel("-");
		jl_13.setBounds(396, 251, 48, 15);
		jp_1.add(jl_13);
		
		jl_14 = new JLabel("-");
		jl_14.setBounds(496, 251, 48, 15);
		jp_1.add(jl_14);
		
		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp_Card.add(jp_2, "sec");
		jp_2.setLayout(null);
		
		jl_15 = new JLabel("\uC0C1\uD488\uBA85");
		jl_15.setBounds(12, 10, 56, 30);
		jp_2.add(jl_15);
		
		jtf_7 = new JTextField();
		jtf_7.setBounds(65, 13, 149, 25);
		jp_2.add(jtf_7);
		jtf_7.setColumns(10);
		
		jl_16 = new JLabel("\uC6D4");
		jl_16.setBounds(238, 18, 19, 15);
		jp_2.add(jl_16);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"}));
		comboBox.setBounds(269, 14, 65, 25);
		jp_2.add(comboBox);
		
		jl_17 = new JLabel("~\uC6D4");
		jl_17.setBounds(346, 18, 31, 15);
		jp_2.add(jl_17);
		
		comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"}));
		comboBox_1.setBounds(377, 13, 65, 25);
		jp_2.add(comboBox_1);
		
		jb_3 = new JButton("\uAC80\uC0C9");
		jb_3.addActionListener(new Jb_3ActionListener());
		jb_3.setBounds(483, 14, 97, 23);
		jp_2.add(jb_3);
		
		jsp = new JScrollPane();
		jsp.setBounds(12, 63, 568, 308);
		jp_2.add(jsp);
		
		jt = new JTable() {
			@Override
			public Class<?> getColumnClass(int column) {
				if(column==1)
					return Icon.class;
				return super.getColumnClass(column);
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);
		
		jp_3 = new JPanel();
		jp_3.setBackground(new Color(255, 255, 255));
		jp_Card.add(jp_3, "thi");
		jp_3.setLayout(null);
		
		jb_4 = new JButton("\uAD6C\uB9E4\uD558\uAE30");
		jb_4.addActionListener(new Jb_4ActionListener());
		jb_4.setBounds(483, 10, 97, 23);
		jp_3.add(jb_4);
		jsp_1 = new JScrollPane();
		jsp_1.setBounds(12, 43, 568, 344);
		jp_3.add(jsp_1);
		
		jt_1 = new JTable() {
			@Override
			public Class<?> getColumnClass(int column) {
				if(column==1)
					return Icon.class;
				return super.getColumnClass(column);
			}
		};
		jt_1.addMouseListener(new Jt_1MouseListener());
		jsp_1.setViewportView(jt_1);
		update();
		setBlues(jb, jb_1, jb_2, jb_3, jb_4);
		setmodel();
		var jls = new JLabel[] {jl_3, jl_4, jl_5};
		for (var event : jls[idx].getMouseListeners()) {
			event.mouseClicked(new MouseEvent(jls[idx], idx, idx, idx, idx, idx, idx, idx, idx, false, idx));
		}
	}
	
	Object[] infos;
	private void page1() {
		try {
			var rs = res("select * from user where u_no = "+uno);
			rs.next();
			jl_6.setIcon(getIcon(rs.getBytes("u_img"), jl_6.getWidth(), jl_6.getHeight()));
			jtf.setText(rs.getString("u_name"));
			jtf_1.setText(rs.getString("u_id"));
			jtf_2.setText(rs.getString("u_pw"));
			var birth = rs.getString("u_birth").split("-");
			jtf_4.setText(birth[0]);
			jtf_5.setText(birth[1]);
			jtf_6.setText(birth[2]);
			infos = new Object[] {rs.getString("u_name"), rs.getString("u_pw"), rs.getString("u_birth")};
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void page2() {
		punos.clear();
		model1.setRowCount(0);
		try {
			var rs = res("select p_no, p_img, p_name, pu.p_s, pu.p_m, pu.p_l, pu.p_xl, pu_date, p_price, pu_no from purchase pu join productlist p using(p_no) where pu.u_no = "+uno+where);
			while(rs.next()) {
				int count = 0;
				String s = "";
				var size = "s,m,l,xl".split(",");
				for (int i = 0; i < 4; i++) {
					count = rs.getInt("p_"+size[i]);
					s += rs.getString("p_"+size[i])+(i!=3?",":"");
				}
				model1.addRow(new Object[] { rs.getInt(1), getIcon(rs.getBytes(2), 80, 80),rs.getString(3), s, rs.getString(8), String.format("%,d원", count*rs.getInt(9))});
				punos.add(rs.getInt("pu_no"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void page3() {
		snos.clear();
		model2.setRowCount(0);
		try {
			var rs = res("select p_no, p_img, p_name, s.p_s, s.p_m, s.p_l, s.p_xl, u_name, p_price, s_no from shoppingbasket s join productlist p using(p_no) join user u on p.u_no = u.u_no where s.u_no = "+uno);
			while(rs.next()) {
				int count = 0;
				String s = "";
				var size = "s,m,l,xl".split(",");
				for (int i = 0; i < 4; i++) {
					count = rs.getInt("p_"+size[i]);
					s += rs.getString("p_"+size[i])+(i!=3?",":"");
				}
				model2.addRow(new Object[] { rs.getInt(1), getIcon(rs.getBytes(2), 80, 80),rs.getString(3), s, rs.getString(8), String.format("%,d원", count*rs.getInt(9))});
				snos.add(rs.getInt("s_no"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	JLabel prev = new JLabel();
	DefaultTableModel model1, model2;
	JPopupMenu menu1, menu2;
	
	private void setmodel() {
		model1 = new DefaultTableModel("번호,이미지,상품명,구매 사이즈,구매 날짜,가격".split(","), 0);
		model2 = new DefaultTableModel("번호,이미지,상품명,구매 사이즈,판매자명,가격".split(","), 0);
		
		jt.setModel(model1);
		jt_1.setModel(model2);
		var render = new DefaultTableCellRenderer() {{setHorizontalAlignment(SwingConstants.CENTER);}};
		for (int i = 0; i < jt.getColumnCount(); i++) {
			if(i!=1) {
				jt.getColumnModel().getColumn(i).setCellRenderer(render);
				jt_1.getColumnModel().getColumn(i).setCellRenderer(render);
			}
		}
		jt.setRowHeight(80);
		jt_1.setRowHeight(80);
		jt.getColumnModel().getColumn(0).setMaxWidth(50);
		jt_1.getColumnModel().getColumn(0).setMaxWidth(50);
		jt.getColumnModel().getColumn(2).setMinWidth(150);
		jt_1.getColumnModel().getColumn(2).setMinWidth(150);
		menu1 = new JPopupMenu();
		JMenuItem item = new JMenuItem("리뷰하러 가기");
		JMenuItem item2 = new JMenuItem("삭제");
		menu1.add(item);
		menu2 = new JPopupMenu();
		menu2.add(item2);
		item.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				showPage(new Review(punos.get(jt.getSelectedRow())));
			}
		});
		item2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					execute("delete from shoppingbasket where s_no = "+snos.get(jt_1.getSelectedRow()));
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				model2.removeRow(jt_1.getSelectedRow());
			}
		});
	}
	ArrayList<Integer> punos = new ArrayList<>();
	ArrayList<Integer> snos = new ArrayList<>();

	@Override
	public void update() {
		try {
			var rs = res("select * from user where u_no = "+uno);
			rs.next();
			jl.setIcon(getIcon(rs.getBytes("u_img"), 40, 40));
			jl_1.setText(rs.getString("u_name"));
			jl_2.setText(String.format("%,d원", rs.getInt("u_price")));
			jtf_3.setText(rs.getString("u_price"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class Jl_5MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			JLabel jl = (JLabel)e.getSource();
			if(jl!=prev) {
				jl.setForeground(Color.blue);
				prev.setForeground(Color.black);
				prev = jl;
			}
			CardLayout card = (CardLayout) jp_Card.getLayout();
			page3();
			card.show(jp_Card, "thi");
		}
	}
	String where = "";
	private class Jl_4MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			JLabel jl = (JLabel)e.getSource();
			if(jl!=prev) {
				jl.setForeground(Color.blue);
				prev.setForeground(Color.black);
				prev = jl;
			}
			CardLayout card = (CardLayout) jp_Card.getLayout();
			comboBox.setSelectedIndex(0);
			comboBox_1.setSelectedIndex(11);
			jtf_7.setText("");
			where = "";
			page2();
			card.show(jp_Card, "sec");
		}
	}
	
	private class Jl_3MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			JLabel jl = (JLabel)e.getSource();
			if(jl!=prev) {
				jl.setForeground(Color.blue);
				prev.setForeground(Color.black);
				prev = jl;
			}
			CardLayout card = (CardLayout) jp_Card.getLayout();
			page1();
			card.show(jp_Card, "fir");
		}
	}
	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if(SwingUtilities.isRightMouseButton(e)) {
				jt.changeSelection(jt.rowAtPoint(e.getPoint()), 0, false, false);
				menu1.show(jt, e.getX(), e.getY());
			}
		}
	}
	private class Jt_1MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if(SwingUtilities.isRightMouseButton(e)) {
				jt_1.changeSelection(jt_1.rowAtPoint(e.getPoint()), 0, false, false);
				menu2.show(jt_1, e.getX(), e.getY());
			}
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			where = " and p.p_name like '%"+jtf_7.getText()+"%' and month(pu_date) between "+comboBox.getSelectedItem()+" and "+comboBox_1.getSelectedItem();
			page2();
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new 충전());
		}
	}
	byte[] Imgdata;
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			JFileChooser jfc = new JFileChooser();
			jfc.setMultiSelectionEnabled(false);
			jfc.setAcceptAllFileFilterUsed(false);
			jfc.setFileFilter(new FileNameExtensionFilter("JPG Images", "jpg"));
			if(jfc.showOpenDialog(null)==jfc.APPROVE_OPTION) {
				File f = jfc.getSelectedFile();
				try {
					Imgdata = Files.readAllBytes(Paths.get(f.getAbsolutePath()));
					jl_6.setIcon(getIcon(Imgdata, jl_6.getWidth(), jl_6.getHeight()));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			Object[] current = {jtf.getText(), jtf_2.getText(), jtf_4.getText()+"-"+jtf_5.getText()+"-"+jtf_6.getText()};
			if(!chage(current)&&Imgdata ==null) {
				msgErr("수정된 곳이 없습니다.");
				cnt = fs.size()-1;
				dispose();
				return;
			}
			try {
				LocalDate date = LocalDate.parse(current[2].toString());
				if(date.isAfter(LocalDate.now())) throw new Exception();
			} catch (Exception e2) {
				msgErr("생년월일 형식을 확인.");
				return;
			}
			String sql = "update user set u_name = ?, u_pw = ?, u_birth = ? "+(Imgdata == null? "" : ", u_img = ? ")+" where u_no = "+uno;
			try {
				var pre = pre(sql);
				if(Imgdata==null)
					preSet(pre, current[0],current[1],current[2]);
				else
					preSet(pre, current[0],current[1],current[2], Imgdata);
				pre.execute();
				msgInfo("정보가 수정되었습니다.");
				cnt = fs.size()-1;
				dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
		}

		private boolean chage(Object[] current) {
			for (int i = 0; i < current.length; i++) {
				if(!infos[i].equals(current[i])) return true;
			}
			return false;
		}
	}
	private class Jb_4ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Payment());
		}
	}
}
