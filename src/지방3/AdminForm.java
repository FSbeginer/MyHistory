package Áö¹æ3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.Random;

public class AdminForm extends BF {

	private JPanel contentPane;
	JLabel jl;
	JPanel jp;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JLabel jl_5;
	JLabel jl_6;
	JLabel jl_7;
	JLabel jl_8;
	JLabel jl_9;
	JLabel jl_10;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminForm frame = new AdminForm();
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
	public AdminForm() {
		setTitle("Score\uB7AD\uD0B9");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 658, 455);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("Score \uB7AD\uD0B9");
		jl.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 0, 618, 62);
		contentPane.add(jl);
		
		jp = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Random r = new Random();
				int prev = 0;
				var jls = new JLabel[] {jl_1, jl_2, jl_3, jl_4, jl_5};
				for (int i = 0; i < 5; i++) {
					Color c = new Color(r.nextInt(125)+130, r.nextInt(125)+130, r.nextInt(125)+130);
					g.setColor(c);
					jls[i].setBackground(c);
					g.fillArc(0, 0, 330, 330, prev, (int) score[i]);
					prev += score[i];
				}
			}
		};
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(40, 72, 345, 334);
		contentPane.add(jp);
		jp.setLayout(null);
		
		jl_1 = new JLabel("");
		jl_1.setOpaque(true);
		jl_1.setBounds(440, 72, 74, 26);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("");
		jl_2.setOpaque(true);
		jl_2.setBounds(440, 108, 74, 26);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("");
		jl_3.setOpaque(true);
		jl_3.setBounds(440, 144, 74, 26);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("");
		jl_4.setOpaque(true);
		jl_4.setBounds(440, 180, 74, 26);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("");
		jl_5.setOpaque(true);
		jl_5.setBounds(440, 216, 74, 26);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("");
		jl_6.setBounds(545, 72, 85, 26);
		contentPane.add(jl_6);
		
		jl_7 = new JLabel("");
		jl_7.setBounds(545, 108, 85, 26);
		contentPane.add(jl_7);
		
		jl_8 = new JLabel("");
		jl_8.setBounds(545, 144, 85, 26);
		contentPane.add(jl_8);
		
		jl_9 = new JLabel("");
		jl_9.setBounds(545, 180, 85, 26);
		contentPane.add(jl_9);
		
		jl_10 = new JLabel("");
		jl_10.setBounds(545, 216, 85, 26);
		contentPane.add(jl_10);
		data();
	}
	double[] score = {0,0,0,0,0};
	private void data() {
		var jls = new JLabel[] {jl_6, jl_7, jl_8, jl_9, jl_10};
		try {
			var rs = res("select *, sum(score) over() max from user u join (select uno from user order by score desc limit 5) sub using(uno);");
			int i = 0;
			while(rs.next()) {
				jls[i].setText(rs.getString("name")+" "+(i+1)+"À§");
				score[i] = rs.getDouble("score") / rs.getDouble("max") * 365.0;
				Object[] infos = new Object[] {rs.getString("name"), rs.getString("grade"), rs.getString("score")};
				jls[i].addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						new RankingInfo(AdminForm.this, infos);
					}
				});
				i++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
