package 지방2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class 충전 extends BF {

	private JPanel contentPane;
	JPanel jp;
	JButton jb;
	JButton jb_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					충전 frame = new 충전();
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
	public 충전() {
		setTitle("\uCDA9\uC804");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 672, 374);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 34, 632, 221);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(1, 0, 10, 0));
		
		jb = new JButton("\uCDA9\uC804");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(437, 302, 97, 23);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uCDE8\uC18C");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(547, 302, 97, 23);
		contentPane.add(jb_1);
		load();
		setBlues(jb, jb_1);
	}

	int[] count = {0,0,0,0,0};
	private void load() {
		for (int i = 0; i < 5; i++) {
			Panel충전 pp = new Panel충전(getIcon("충전이미지/"+(i+1)+".jpg", 100, 100));
			int idx= i;
			pp.jl_1.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					count[idx] = Math.max(0, count[idx]-1);
					pp.jl_2.setText(count[idx]+"");
				}
			});
			pp.jl_3.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					count[idx] = count[idx]+1;
					pp.jl_2.setText(count[idx]+"");
				}
			});
			jp.add(pp);
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			cnt = fs.size()-1;
			dispose();
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(msgCon("충전하시겠습니까?")==JOptionPane.OK_OPTION) {
				int sum =0;
				int[] arr = {500, 1000, 5000, 10000, 50000};
				for (int i = 0; i < 5; i++) {
					sum += arr[i]*count[i];
				}
				try {
					execute("update user set u_price = u_price+ "+sum+" where u_no = "+uno);
					msgInfo("충전이 완료되었습니다.");
					dispose();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		}
	}
}
