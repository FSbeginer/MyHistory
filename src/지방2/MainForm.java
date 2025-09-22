package 지방2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainForm extends BF {

	private JPanel contentPane;
	JLabel jl;
	JTextField jtf;
	JButton jb;
	JButton jb_1;
	JScrollPane jsp;
	public static JTree tree;
	JScrollPane jsp_1;
	JPanel jp;
	JPanel jp_1;
	JButton jb_2;
	JButton jb_3;
	JButton jb_4;
	JPanel jp_2;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainForm frame = new MainForm();
					fs.add(frame);
					frame.setLocationRelativeTo(null);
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
	public MainForm() {
		setTitle("\uBA54\uC778");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 868, 492);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("ClothingStore");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setBounds(12, 10, 144, 43);
		contentPane.add(jl);
		
		jtf = new JTextField();
		jtf.setBounds(156, 23, 180, 27);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jb = new JButton("\uAC80\uC0C9");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(372, 25, 97, 23);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uB85C\uADF8\uC778");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(489, 25, 97, 23);
		contentPane.add(jb_1);
		
		jsp = new JScrollPane();
		jsp.setBounds(12, 61, 106, 382);
		contentPane.add(jsp);
		
		tree = new JTree(root = new DefaultMutableTreeNode("전체"));
		tree.addMouseListener(new TreeMouseListener());
		jsp.setViewportView(tree);
		
		jsp_1 = new JScrollPane();
		jsp_1.setBounds(130, 63, 698, 380);
		contentPane.add(jsp_1);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp_1.setViewportView(jp);
		jp.setLayout(null);
		
		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		jp_1.setBounds(12, 10, 672, 55);
		jp.add(jp_1);
		jp_1.setLayout(null);
		
		jb_2 = new JButton("\uAC00\uACA9\uC21C(\u2193)");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setBounds(12, 22, 97, 23);
		jp_1.add(jb_2);
		
		jb_3 = new JButton("\uAC00\uACA9\uC21C(\u2191)");
		jb_3.addActionListener(new Jb_3ActionListener());
		jb_3.setBounds(122, 22, 97, 23);
		jp_1.add(jb_3);
		
		jb_4 = new JButton("\uBCC4\uC810\uC21C(\u2193)");
		jb_4.addActionListener(new Jb_4ActionListener());
		jb_4.setBounds(235, 22, 97, 23);
		jp_1.add(jb_4);
		
		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp_2.setBounds(680, 10, 148, 43);
		contentPane.add(jp_2);
		jp_2.setLayout(null);
		
		jl_1 = new JLabel("");
		jl_1.addMouseListener(new Jl_1MouseListener());
		jl_1.setBounds(0, 0, 45, 43);
		jp_2.add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setBounds(57, 0, 91, 22);
		jp_2.add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setBounds(57, 21, 91, 22);
		jp_2.add(jl_3);
		setBlues(jb, jb_1);
		setWhites(jb_2, jb_3, jb_4);
		settree();
		load();
	}	
	DefaultMutableTreeNode root;
	ArrayList<Integer> cnos = new ArrayList<>();
	ArrayList<Integer> sbnos = new ArrayList<>();
	ArrayList<DefaultMutableTreeNode> category = new ArrayList<DefaultMutableTreeNode>();
	ArrayList<DefaultMutableTreeNode> subcategory = new ArrayList<DefaultMutableTreeNode>();
	private void settree() {
		try (var rs = res("select * from category")) {
			while(rs.next()) {
				DefaultMutableTreeNode node = new DefaultMutableTreeNode(rs.getString("c_name"));
				var rs2 = res("select * from subcategory where c_no = "+rs.getInt("c_no"));
				while(rs2.next()) {
					DefaultMutableTreeNode sub = new DefaultMutableTreeNode(rs2.getString("sb_name"));
					node.add(sub);
					subcategory.add(sub);
				}
				root.add(node);
				category.add(node);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	String where = "", like = "", order = "";
	private void load() {
		for (var comp: jp.getComponents()) {
			if(comp!=jp_1)
				jp.remove(comp);
		}
		cnos.clear();
		sbnos.clear();
		try {
			var rs = res("with sub as(select p_no, avg(r_star) as star from review r join purchase pu using(pu_no) group by p_no) select * from productlist p left join salelist sa using(p_no) left join subcategory sb using(sb_no) left join category c using(c_no) left join sub using(p_no) "+where+like+order);
			int i = 0, w = (jsp_1.getWidth())/5+10, h = 170;
			while(rs.next()) {
				PanelMain pp = new PanelMain(getIcon(rs.getBytes("p_img"), w, h-24), rs.getString("p_name"), rs.getInt("p_price"), rs.getDate("start_date"), rs.getDate("end_date"), rs.getInt("sa_sale"));
				pp.setSize(w, h);
				pp.setLocation(10+(w+10)*(i%4), jp_1.getHeight()+10+( h+10)*(i/4));
				int pno = rs.getInt("p_no");
				pp.jl.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if(uno==0) {
							msgErr("로그인을 해주세요.");
							showPage(new LoginForm());
						}
						else {
							showPage(new ProductInfo(pno));
						}
					}
				});
				if(!sbnos.contains(rs.getInt("sb_no")))
					sbnos.add(rs.getInt("sb_no"));
				if(!cnos.contains(rs.getInt("c_no")))
					cnos.add(rs.getInt("c_no"));
				jp.add(pp);
				i++;
			}
			jp.setPreferredSize(new Dimension(jsp_1.getWidth()-25, 10+jp_1.getHeight()+(h+10)*(i/4+(i%4==0?0:1))));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		jp.repaint();
		jp.revalidate();
	}

	@Override
	public void update() {
		if(uno!=0) {
			try {
				var rs = res("select * from user where u_no = "+uno);
				rs.next();
				jl_1.setIcon(getIcon(rs.getBytes("u_img"), 40, 40));
				jl_2.setText(rs.getString("u_name"));
				jl_3.setText(String.format("%,d원", rs.getInt("u_price")));
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		jb_1.setVisible(uno==0);
		jp_2.setVisible(uno!=0);
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new LoginForm());
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			like = (where.isBlank()? " where ":" and ")+" p_name like '%"+jtf.getText()+"%' ";
			order = "";
			load();
			closeall();
			if(sbnos.size()==1) {
				TreePath path = new TreePath(subcategory.get(sbnos.get(0)-1).getPath());
				tree.setSelectionPath(path);
			}
			else if(cnos.size()==1) {
				TreePath path = new TreePath(category.get(cnos.get(0)-1).getPath());
				tree.setSelectionPath(path);
			}
			else if(cnos.size()==0&&sbnos.size()==0) {
				msgErr("검색 결과가 없습니다.");
				where ="";
				like = "";
				jtf.setText("");
				load();
			}
		}

		private void closeall() {
			for (var node : category) {
				TreePath path = new TreePath(node.getPath());
				tree.collapsePath(path);
			}
			TreePath path = new TreePath(root.getPath());
			tree.collapsePath(path);
			tree.setSelectionPath(path);
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			order = " order by cast(p_price as unsigned) desc ";
			load();
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			order = " order by cast(p_price as unsigned) ";
			load();
		}
	}
	private class Jb_4ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			order = " order by star desc, p_name";
			load();
		}
	}
	private class TreeMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
			order = "";
			like = "";
			if(category.contains(node)) {
				where = " where c_name = '" + node.getUserObject()+"' ";
			}
			else if(subcategory.contains(node)) {
				where = " where sb_name = '" + node.getUserObject()+"' ";
			}
			else {
				where = "";
			}
			load();
		}
	}
	private class Jl_1MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			showPage(new Management());
		}
	}
}
