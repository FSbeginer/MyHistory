package 瘤规2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.sql.SQLException;

import javax.swing.JScrollPane;

public class ShowReview extends BF {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ShowReview frame = new ShowReview(1);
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
	public ShowReview(int pno) {
		setTitle("\uB9AC\uBDF0");
		this.pno = pno;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 321, 442);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("New label");
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 10, 281, 22);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uB9AC\uBDF0 0");
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jl_1.setFont(new Font("奔覆", Font.BOLD, 22));
		jl_1.setBounds(12, 42, 281, 52);
		contentPane.add(jl_1);
		
		jsp = new JScrollPane();
		jsp.setBounds(12, 102, 281, 291);
		contentPane.add(jsp);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(null);
		
		try {
			var rs = res("select * from productlist where p_no = "+pno);
			rs.next();
			jl.setText("力前疙: "+rs.getString("p_name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
				
		load();
	}
	private void load() {
		try {
			var rs =res("select * from review r join purchase pu using(pu_no) join user u using(u_no) join productlist p using (p_no) where p_no = "+pno+" order by pu_date");
			int w = jsp.getWidth()-25, h = 80;
			int i = 0;
			while(rs.next()) {
				PanelShowReview pp = new PanelShowReview(getIcon(rs.getBytes("p_img"), 80, 80), rs.getString("u_name"),rs.getString("r_star"), rs.getString("r_content"));
				pp.setSize(w, 80);
				pp.setLocation(0, 90*i);
				jp.add(pp);
				i++;
			}
			jp.setPreferredSize(new Dimension(w, 90*i));
			jl_1.setText("府轰 "+i);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
