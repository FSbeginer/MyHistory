package 지방2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ProductInfo extends BF {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductInfo frame = new ProductInfo(1);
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
	int pno;
	JLabel jl;
	JLabel jl_1;
	JScrollPane jsp;
	JPanel jp;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JLabel jl_5;
	JLabel jl_6;
	JPanel jp_button;
	JButton jb;
	JButton jb_1;
	JPanel jp_star;
	public ProductInfo(int pno) {
		this.pno = pno;
		setTitle("\uC0C1\uD488");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 767, 366);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("");
		jl.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl.setBounds(12, 24, 222, 275);
		contentPane.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setBounds(246, 24, 231, 29);
		contentPane.add(jl_1);
		
		jsp = new JScrollPane();
		jsp.setBounds(509, 24, 230, 275);
		contentPane.add(jsp);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(null);
		
		jl_2 = new JLabel("\uD3C9\uC810:");
		jl_2.setBounds(246, 50, 39, 29);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setBounds(246, 77, 231, 29);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("New label");
		jl_4.setBounds(246, 103, 231, 29);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("New label");
		jl_5.setBounds(246, 134, 231, 29);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("\uCD1D \uAE08\uC561: 0");
		jl_6.setBounds(246, 235, 231, 29);
		contentPane.add(jl_6);
		
		jp_button = new JPanel();
		jp_button.setBackground(new Color(255, 255, 255));
		jp_button.setBounds(246, 173, 231, 56);
		contentPane.add(jp_button);
		jp_button.setLayout(new GridLayout(1, 0, 10, 0));
		
		jb = new JButton("\uAD6C\uB9E4");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(246, 274, 97, 23);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uC7A5\uBC14\uAD6C\uB2C8");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(380, 274, 97, 23);
		contentPane.add(jb_1);
		
		jp_star = new JPanel();
		jp_star.setBackground(new Color(255, 255, 255));
		jp_star.setBounds(297, 50, 178, 29);
		contentPane.add(jp_star);
		jp_star.setLayout(new GridLayout(1, 0, 0, 0));
		setBlues(jb, jb_1);
		load();
	}
	
	int[] count = {0,0,0,0};
	int sum = 0;
	private void load() {
		jp_button.removeAll();
		jp_star.removeAll();
		count = new int[] {0,0,0,0};
		settext();
		try {
			var rs = res("with sub as(select p_no, avg(r_star) as star from review r join purchase pu using(pu_no) group by p_no) select * from productlist p left join salelist sa using(p_no) left join subcategory sb using(sb_no) left join category c using(c_no) left join sub using(p_no) left join user u using(u_no) where p_no = "+pno);
			rs.next();
			jl.setIcon(getIcon(rs.getBytes("p_img"), jl.getWidth(), jl.getHeight()));
			jl_1.setText("제품명: "+rs.getString("p_name"));
			jl_3.setText("판매자: "+rs.getString("u_name"));
			jl_4.setText("카테고리: "+rs.getString("c_name")+"/"+rs.getString("sb_name"));
			price = rs.getInt("p_price");
			if(isSale(rs.getDate("start_date"), rs.getDate("end_date")))
				price -= getDiscount(price, rs.getInt("sa_sale"));
			jl_5.setText("상품 금엑: "+String.format("%,d",price));
			int star = rs.getInt("star");
			for (int i = 1; i <= 5; i++) {
				JLabel jl = new JLabel();
				if(star-i>=0) {
					jl.setIcon(getIcon("별점이미지/1.jpg", 25, 25));
				}
				else
					jl.setIcon(getIcon("별점이미지/2.jpg", 25, 25));
				jp_star.add(jl);
				jl.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						showPage(new ShowReview(pno));
					}
				});
			}
			var s="s,m,l,xl".split(","); 
			for (int i = 0; i < 4; i++) {
				PanelSizebutton p = new PanelSizebutton(s[i], rs.getInt("p_"+s[i]));
				int idx = i;
				p.jl.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if(p.jl.isEnabled()) {
							count[idx] = Math.max(0, count[idx]-1);
							p.jl_1.setText(count[idx]+"");
							settext();
						}
					}
				});
				p.jl_2.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if(p.jl.isEnabled()) {
							count[idx] = Math.min(p.max, count[idx]+1);
							p.jl_1.setText(count[idx]+"");
							settext();
						}
					}
				});
				jp_button.add(p);
			}
			subload(rs.getInt("sb_no"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	private void subload(int sbno) {
		jp.removeAll();
		try {
			var rs = res("select * from productlist where sb_no = "+sbno+" and p_no !="+pno);
			int w = jsp.getWidth()-25, h = jsp.getHeight()/2;
			int  i = 0;
			while(rs.next()) {
				JPanel pp = new JPanel(new BorderLayout());
				JLabel jlimg = new JLabel(getIcon(rs.getBytes("p_img"), w, h-20));
				JLabel name = new JLabel();
				String txt = rs.getString("p_name");
				if(txt.length()>20)
					txt = txt.substring(0, 20)+"...";
				name.setText(txt);
				pp.add(jlimg);
				pp.add(name,"South");
				int ppno = rs.getInt("p_no");
				jlimg.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						pno = ppno;
						load();
					}
				});
				pp.setSize(w, h);
				pp.setBackground(Color.white);
				pp.setLocation(0, h*i);
				jp.add(pp);
				i++;
			}
			jp.setPreferredSize(new Dimension(w, h*i));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		jp.repaint();
		jp.revalidate();
	}

	int price;
	private void settext() {
		sum = 0;
		for (int i = 0; i < count.length; i++) {
			sum += price * count[i];
		}
		jl_6.setText(String.format("총 금액: %,d", sum));
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			
			if(sum==0)
			{
				msgErr("사이즈를 선택해주세요.");
				return;
			}
			try {
				var pre = pre("insert into shoppingbasket values(0,?,?,?,?,?,?)");
				preSet(pre, pno, uno, count[0], count[1], count[2], count[3]);
				pre.execute();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			showPage(new Payment());
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(sum==0)
			{
				msgErr("사이즈를 선택해주세요.");
				return;
			}
			try {
				var pre = pre("insert into shoppingbasket values(0,?,?,?,?,?,?)");
				preSet(pre, pno, uno, count[0], count[1], count[2], count[3]);
				pre.execute();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			showPage(new Mypage(2));
		}
	}
}
