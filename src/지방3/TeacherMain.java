package Áö¹æ3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.sql.SQLException;

import javax.swing.JScrollPane;
import java.awt.event.WindowEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TeacherMain extends BF {

	private JPanel contentPane;
	JLabel jl;
	JButton jb;
	JButton jb_1;
	JLabel jl_1;
	JLabel jl_2;
	JScrollPane jsp;
	JPanel jp;
	JLabel jl_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TeacherMain frame = new TeacherMain();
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
	public TeacherMain() {
		addWindowListener(new ThisWindowListener());
		setTitle("\uC120\uC0DD\uB2D8 \uBA54\uC778");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 637, 472);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("New label");
		jl.setBounds(53, 0, 130, 52);
		contentPane.add(jl);
		
		jb = new JButton("\uC9C8\uBB38 \uBAA9\uB85D");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(42, 105, 141, 43);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uD1B5\uACC4");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(42, 224, 141, 43);
		contentPane.add(jb_1);
		
		jl_1 = new JLabel("New label");
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 16));
		jl_1.setBounds(42, 382, 225, 41);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uB2F5\uBCC0\uD558\uC9C0 \uC54A\uC740 \uC9C8\uBB38");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 13));
		jl_2.setBounds(229, 41, 275, 34);
		contentPane.add(jl_2);
		
		jsp = new JScrollPane();
		jsp.setBounds(229, 85, 355, 291);
		contentPane.add(jsp);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(null);
		
		jl_3 = new JLabel("New label");
		jl_3.setBounds(12, 10, 309, 138);
		jp.add(jl_3);
		addLogo();
		update();
		load();
		setGreen(jb, jb_1);
	}
	private void load() {
		jp.removeAll();
		try (var rs = res("select * from catalog c join user u using(uno) where explan is null and tno ="+uno)) {
			int i = 0;
			while(rs.next()) {
				PanelTeacherMain310130 pp = new PanelTeacherMain310130(getIcon("user/"+rs.getInt("uno")+".jpg", 95, 95), rs.getString("title"), rs.getString("name"), rs.getString("grade"));
				pp.setLocation(10, 10+(130+10)*i);
				int cno = rs.getInt("cno");
				pp.jl.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if(e.getClickCount()==2) {
							var t = new SolvedQuestion(cno);
							t.addWindowListener(new WindowAdapter() {
								public void windowClosed(java.awt.event.WindowEvent e) {
									load();
								};
							});
							showPage(t);
						}
					}
				});
				jp.add(pp);
				i++;
			}
			jp.setPreferredSize(new Dimension(jsp.getWidth()-25, 10+140*i));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		jp.repaint();
		jp.revalidate();
	}

	@Override
	public void update() {
		try (var rs = res("select name, count(explan) / count(*) * 100 per from catalog c join teacher t using(tno) where tno = "+uno+" group by tno;")) {
			rs.next();
			jl.setText("<html><font size = 5>"+rs.getString(1)+"</font> ¼±»ý´Ô,<br>È¯¿µÇÕ´Ï´Ù.");
			jl_1.setText("³» ´äº¯·ü: "+rs.getInt("per")+"%");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class ThisWindowListener extends WindowAdapter {
		@Override
		public void windowClosed(WindowEvent e) {
			msgInfo("·Î±×¾Æ¿ô µÇ¾ú½À´Ï´Ù.");
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new QuestionList());
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Åë°è());
		}
	}
}
