package 지방2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Management extends BF {

	private JPanel contentPane;
	JButton jb;
	JButton jb_1;
	JButton jb_2;
	JButton jb_3;
	JButton jb_4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Management frame = new Management();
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
	public Management() {
		setTitle("\uAD00\uB9AC");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 240, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jb = new JButton("\uB85C\uADF8\uC544\uC6C3");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(26, 30, 163, 33);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uC815\uBCF4\uC218\uC815");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(26, 73, 163, 33);
		contentPane.add(jb_1);
		
		jb_2 = new JButton("\uAD6C\uB9E4\uBAA9\uB85D");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setBounds(26, 116, 163, 33);
		contentPane.add(jb_2);
		
		jb_3 = new JButton("\uC7A5\uBC14\uAD6C\uB2C8");
		jb_3.addActionListener(new Jb_3ActionListener());
		jb_3.setBounds(26, 159, 163, 33);
		contentPane.add(jb_3);
		
		jb_4 = new JButton("\uC0C1\uD488\uB4F1\uB85D");
		jb_4.addActionListener(new Jb_4ActionListener());
		jb_4.setBounds(26, 202, 163, 33);
		contentPane.add(jb_4);
		setBlues(jb, jb_1, jb_2, jb_3, jb_4);
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			msgErr("로그아웃 되었습니다.");
			uno = 0;
			dispose();
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Mypage(0));
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Mypage(1));
		}
	}
	private class Jb_3ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new Mypage(2));
		}
	}
	private class Jb_4ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new ProductRes());
		}
	}
}
