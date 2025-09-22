package Áö¹æ2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JCheckBox;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Payment extends BF {

	private JPanel contentPane;
	JCheckBox checkBox;
	JScrollPane jsp;
	JPanel jp;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JButton jb;
	JButton jb_1;
	JLabel jl_4;
	JLabel jl_5;
	JLabel jl_6;
	JLabel jl_7;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Payment frame = new Payment();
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
	public Payment() {
		setTitle("\uACB0\uC81C");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 514);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		checkBox = new JCheckBox("\uC804\uCCB4 \uC120\uD0DD");
		checkBox.addActionListener(new CheckBoxActionListener());
		checkBox.setBackground(new Color(255, 255, 255));
		checkBox.setBounds(8, 6, 115, 23);
		contentPane.add(checkBox);
		
		jsp = new JScrollPane();
		jsp.setBounds(8, 45, 414, 192);
		contentPane.add(jsp);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(null);
		
		jl = new JLabel("\uCDA9\uC804 \uC794\uC561");
		jl.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(8, 247, 147, 32);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uC8FC\uBB38 \uAE08\uC561");
		jl_1.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jl_1.setBounds(8, 289, 147, 32);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uD560\uC778 \uAE08\uC561");
		jl_2.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jl_2.setBounds(8, 331, 147, 32);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uACB0\uC81C \uAE08\uC561");
		jl_3.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_3.setHorizontalAlignment(SwingConstants.CENTER);
		jl_3.setBounds(8, 373, 147, 32);
		contentPane.add(jl_3);
		
		jb = new JButton("\uCDE8\uC18C");
		jb.setBounds(8, 432, 179, 32);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uACB0\uC81C\uD558\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(243, 432, 179, 32);
		contentPane.add(jb_1);
		
		jl_4 = new JLabel("\uCDA9\uC804 \uC794\uC561");
		jl_4.setHorizontalAlignment(SwingConstants.CENTER);
		jl_4.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_4.setBounds(275, 247, 147, 32);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("\uC8FC\uBB38 \uAE08\uC561");
		jl_5.setHorizontalAlignment(SwingConstants.CENTER);
		jl_5.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_5.setBounds(275, 289, 147, 32);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("\uD560\uC778 \uAE08\uC561");
		jl_6.setHorizontalAlignment(SwingConstants.CENTER);
		jl_6.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_6.setBounds(275, 331, 147, 32);
		contentPane.add(jl_6);
		
		jl_7 = new JLabel("\uACB0\uC81C \uAE08\uC561");
		jl_7.setHorizontalAlignment(SwingConstants.CENTER);
		jl_7.setFont(new Font("±¼¸²", Font.BOLD, 12));
		jl_7.setBounds(275, 373, 147, 32);
		contentPane.add(jl_7);
		setBlues(jb, jb_1);
		settext();
		load();
	}

	private void load() {
		try {
			var rs = res("select * from shoppingbasket s join productlist p using(p_no) left join salelist sa using(p_no) where s.u_no = "+uno);
			int fuck = 0, w= jsp.getWidth()-25, h = 80;
			while(rs.next()) {
				int price = rs.getInt("p_price");
				int count = 0;
				var s = "s,m,l,xl".split(",");
				String size ="";
				for (int i = 0; i < s.length; i++) {
					count += rs.getInt("p_"+s[i]);
					size += rs.getString("p_"+s[i])+" ";
				}
				int discount = 0;
				if(isSale(rs.getDate("start_date"), rs.getDate("end_date")))
					discount = getDiscount(price, rs.getInt("sa_sale"));
				PanelPayment pp = new PanelPayment(getIcon(rs.getBytes("p_img"), 80, 80), rs.getString("p_name"), (price-discount)*count, discount, rs.getInt("s_no"), size, rs.getInt("p_no"));
				plist.add(pp);
				pp.setSize(w, h);
				pp.setLocation(0, 90*fuck);
				jp.add(pp);
				pp.checkBox.addItemListener(new ItemListener() {
					public void itemStateChanged(ItemEvent e) {
						settext();
						if(!pp.checkBox.isSelected())
							checkBox.setSelected(false);
					}
				});;
				fuck++;
			}
			jp.setPreferredSize(new Dimension(w, 90*fuck));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	int sum, dis, point;
	ArrayList<PanelPayment> plist = new ArrayList<>();
	private void settext() {
		sum = 0;
		dis = 0;
		boolean every = true;
		for (var pp : plist) {
			if(pp.checkBox.isSelected()) {
				sum += pp.price;
				dis += pp.discount;
			}
		}
		
		NumberFormat f = NumberFormat.getCurrencyInstance(Locale.KOREA);
		try {
			var rs = res("select * from user where u_no ="+uno);
			rs.next();
			point =rs.getInt("u_price");
			jl_4.setText(f.format(rs.getInt("u_price")));
			jl_5.setText(f.format(sum));
			jl_6.setText(f.format(dis));
			jl_7.setText(f.format(sum-dis));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private class CheckBoxActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(checkBox.isSelected())
				for (var pp : plist) {
					pp.checkBox.setSelected(true);
				}
			else
				for (var pp : plist) {
					pp.checkBox.setSelected(false);
				}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(sum-dis>point) {
				var t = new ÃæÀü();
				t.addWindowListener(new WindowAdapter() {
					@Override
					public void windowClosed(WindowEvent e) {
						settext();
					}
				});
				showPage(t);
				return;
			}
			try {
				execute("update user set u_price = u_price- "+(sum-dis)+" where u_no = "+uno);
				for (var pp : plist) {
					if(pp.checkBox.isSelected()) {
						execute("delete from shoppingbasket where sno = "+pp.sno);
						var pre = pre("insert into purchase values(0, ?, ?, ?, ?, ?, ?, ?)");
						var s = pp.size.split(" ");
						preSet(pre, LocalDate.now(), pp.pno, uno, s[0], s[1], s[2], s[3]);
						pre.execute();
					}
				}
				msgInfo("°áÁ¦°¡ ¿Ï·áµÇ¾ú½À´Ï´Ù.");
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
