package Áö¹æ2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.Font;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;

import java.awt.CardLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ProductRes extends BF {

	private JPanel contentPane;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JTextField jtf;
	JTextField jtf_1;
	JPanel jp;
	JButton jb;
	JPanel jp_1;
	JPanel jp_2;
	JPanel jp_3;
	JButton jb_1;
	JComboBox comboBox;
	JComboBox comboBox_1;
	JTextField jtf_2;
	JTextField jtf_3;
	JButton jb_2;
	JButton jb_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductRes frame = new ProductRes();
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
	public ProductRes() {
		setTitle("\uC0C1\uD488\uB4F1\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 692, 353);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("");
		jl.addMouseListener(new JlMouseListener());
		jl.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl.setBounds(12, 10, 244, 281);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uC0C1\uD488\uBA85");
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_1.setBounds(268, 10, 72, 30);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uAC00\uACA9");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_2.setBounds(268, 50, 72, 30);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uCE74\uD14C\uACE0\uB9AC");
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_3.setBounds(268, 90, 72, 30);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uC11C\uBE0C \uCE74\uD14C\uACE0\uB9AC");
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_4.setBounds(268, 130, 89, 30);
		contentPane.add(jl_4);
		
		jtf = new JTextField();
		jtf.setBounds(363, 10, 292, 30);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(363, 50, 292, 30);
		contentPane.add(jtf_1);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(308, 170, 347, 94);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(1, 0, 30, 0));
		
		jb = new JButton("\uC800\uC7A5");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(559, 274, 97, 23);
		contentPane.add(jb);
		
		
		jp_1 = new JPanel();
		jp_1.setBounds(363, 95, 292, 65);
		contentPane.add(jp_1);
		jp_1.setLayout(new CardLayout(0, 0));
		
		jp_2 = new JPanel();
		jp_2.setBackground(new Color(255, 255, 255));
		jp_1.add(jp_2, "name_4666404860500");
		jp_2.setLayout(null);
		
		jb_1 = new JButton("\uC9C1\uC811 \uC785\uB825");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(196, 0, 97, 26);
		jp_2.add(jb_1);
		
		comboBox = new JComboBox();
		comboBox.setBounds(0, 0, 180, 26);
		jp_2.add(comboBox);
		
		comboBox_1 = new JComboBox();
		comboBox_1.setBounds(0, 40, 180, 25);
		jp_2.add(comboBox_1);
		
		jp_3 = new JPanel();
		jp_3.setBackground(new Color(255, 255, 255));
		jp_1.add(jp_3, "name_4668178406500");
		jp_3.setLayout(null);
		
		jtf_2 = new JTextField();
		jtf_2.setBounds(0, 0, 202, 28);
		jp_3.add(jtf_2);
		jtf_2.setColumns(10);
		
		jtf_3 = new JTextField();
		jtf_3.setColumns(10);
		jtf_3.setBounds(0, 37, 202, 28);
		jp_3.add(jtf_3);
		
		jb_2 = new JButton("\uB4F1\uB85D");
		jb_2.setBounds(214, 2, 78, 23);
		jp_3.add(jb_2);
		
		jb_3 = new JButton("\uB4F1\uB85D");
		jb_3.setBounds(214, 39, 78, 23);
		jp_3.add(jb_3);
		load();
		setBlues(jb, jb_1, jb_2, jb_3);
	}
	
	int[] count = {0,0,0,0};
	List<String> category = new ArrayList<String>();
	List<String> subcategory = new ArrayList<String>();
	
	private void load() {
		var s = "s,m,l,xl".split(",");
		for (int i = 0; i < 4; i++) {
			PanelProductRes pp = new PanelProductRes(s[i]);
			int idx = i;
			pp.jl_down.addMouseListener(new MouseAdapter() {
				@Override
				public void mousePressed(MouseEvent e) {
					count[idx] = Math.max(0, count[idx]-1);
					pp.jl_1.setText(count[idx]+"");
				}
			});
			pp.jl_up.addMouseListener(new MouseAdapter() {
				@Override
				public void mousePressed(MouseEvent e) {
					count[idx] = count[idx]+1;
					pp.jl_1.setText(count[idx]+"");
				}
			});
			jp.add(pp);
		}
		
		try (var rs = res("select * from category")) {
			while(rs.next()) {
				category.add(rs.getString("c_name"));
				comboBox.addItem(rs.getString("c_name"));
			}
		} catch (SQLException e) {
		}
		
		try (var rs = res("select * from subcategory")) {
			while(rs.next()) {
				subcategory.add(rs.getString("sb_name"));
				comboBox_1.addItem(rs.getString("sb_name"));
			}
		} catch (SQLException e) {
		}
	}
	
	boolean flag = false;
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
		    var card = (CardLayout)jp_1.getLayout();
		    card.next(jp_1);
		    flag = true;
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(jtf.getText().isEmpty()||jtf_1.getText().isEmpty()||(flag&&(jtf_2.getText().isEmpty()||jtf_3.getText().isEmpty()))) {
				msgErr("ºóÄ­ÀÌ Á¸ÀçÇÕ´Ï´Ù.");
				return;
			}
			if(jl.getIcon()==null) {
				msgErr("ÀÌ¹ÌÁö¸¦ ¼±ÅÃÇØÁÖ¼¼¿ä.");
				return;
			}
			
			var cate = jtf_2.getText();
			var sub = jtf_3.getText();
			
			int cno = 0, sbno = 0;
			if(flag) {
				try {
					var addCategory = pre("insert into category values(0, ?)");
					preSet(addCategory, cate);
					addCategory.execute();
					var rs = res("select c_no from category order by 1 desc limit 1");
					rs.next();
					cno = rs.getInt(1);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				try {
					var addSubcategory = pre("insert into subcategory values(0, ?, ?)");
					preSet(addSubcategory, sub, cno);
					addSubcategory.execute();
					var rs = res("select sb_no from subcategory order by 1 desc limit 1");
					rs.next();
					sbno = rs.getInt(1);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
			
			try {
				var pre = pre("insert into productlist values(0, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
				preSet(pre, jtf.getText(), jtf_1.getText(), flag? sbno : comboBox_1.getSelectedIndex()+1, uno, count[0], count[1], count[2], count[3], fileData);
				pre.execute();
				msgInfo("»óÇ°µî·ÏÀÌ ¿Ï·áµÇ¾ú½À´Ï´Ù.");
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
		}
	}
	
	private File selectedFile;
	private byte[] fileData;
	
	private class JlMouseListener extends MouseAdapter {

		@Override
		public void mouseClicked(MouseEvent e) {
			JFileChooser jfc = new JFileChooser();
			jfc.setMultiSelectionEnabled(false);
			jfc.setAcceptAllFileFilterUsed(false);
			jfc.setFileFilter(new FileNameExtensionFilter("JPG Images", "jpg"));
			if(jfc.showOpenDialog(null)==jfc.APPROVE_OPTION) {
				selectedFile = jfc.getSelectedFile();
				try {
					fileData = Files.readAllBytes(Paths.get(selectedFile.getAbsolutePath()));
					jl.setIcon(new ImageIcon(ImageIO.read(selectedFile).getScaledInstance(jl.getWidth(), jl.getHeight(), 4)));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
		}
	}
}
