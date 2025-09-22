package Test_3_50;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.MatteBorder;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.LocalDate;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FindAccount extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JTextField jtf;
	private JTextField jtf_1;
	private JButton jb;
	private JButton jb_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FindAccount frame = new FindAccount();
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
	public FindAccount() {
		setTitle("\uC544\uC774\uB514/\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 662, 371);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("\uC544\uC774\uB514 / \uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 17));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 646, 57);
		contentPane.add(jl);

		JRadioButton radioButton = new JRadioButton("\uC544\uC774\uB514 \uCC3E\uAE30");
		radioButton.addActionListener(new RadioButtonActionListener());
		radioButton.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		radioButton.setBackground(new Color(255, 255, 255));
		radioButton.setBounds(64, 74, 121, 23);
		contentPane.add(radioButton);

		JRadioButton radioButton_1 = new JRadioButton("\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		radioButton_1.addActionListener(new RadioButton_1ActionListener());
		radioButton_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		radioButton_1.setBackground(Color.WHITE);
		radioButton_1.setBounds(440, 74, 121, 23);
		contentPane.add(radioButton_1);

		jl_1 = new JLabel("\uC804\uD654\uBC88\uD638");
		jl_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_1.setBounds(31, 133, 141, 38);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC0DD\uB144\uC6D4\uC77C");
		jl_2.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_2.setBounds(31, 200, 141, 38);
		contentPane.add(jl_2);

		jtf = new JTextField();
		jtf.addKeyListener(new JtfKeyListener());
		jtf.setBounds(206, 133, 302, 38);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(206, 200, 302, 38);
		contentPane.add(jtf_1);

		jb = new JButton("\uC544\uC774\uB514 \uCC3E\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb.setBounds(31, 274, 260, 38);
		contentPane.add(jb);

		jb_1 = new JButton("\uB3CC\uC544\uAC00\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb_1.setBounds(356, 274, 260, 38);
		contentPane.add(jb_1);

		ButtonGroup bg = new ButtonGroup();
		bg.add(radioButton);
		bg.add(radioButton_1);
		radioButton.setSelected(true);

		setButton(contentPane);
	}

	private class JtfKeyListener extends KeyAdapter {
		@Override
		public void keyReleased(KeyEvent e) {
			var txt = jtf.getText();
			if (txt.length() == 11) {
				jtf_1.requestFocus();
				jtf.setText(txt.replaceAll("^([0-9]{3})([0-9]{4})([0-9]{4})$", "$1-$2-$3"));
			}
		}
	}

	private class RadioButtonActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jb.setText("아이디 찾기");
			jl_2.setText("생년월일");
		}
	}

	private class RadioButton_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jl_2.setText("아이디");
			jb.setText("비밀번호 찾기");
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			FindAccount.this.dispose();
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (isEmpty(jtf, jtf_1))
				return;
			try {
				if (jb.getText().equals("아이디 찾기")) {
					LocalDate.parse(jtf_1.getText());
				}
				
				String sql = "select * from information i join user u using(uno) where i.phone = ? and "+(jb.getText().equals("아이디 찾기")? " i.birth = ?":" u.id = ?");
				
				var pre = Connect.pre(sql);
				Connect.preSet(pre, jtf.getText(), jtf_1.getText());
				var rs = pre.executeQuery();
				if(!rs.next()) {
					msgErr("존재하지 않는 "+(jb.getText().equals("아이디 찾기")?"전화번호/생년월일 입니다.":"아이디/전화번호 입니다."));
					rs.close();
					pre.close();
					return;
				}
				
				msgInfo(rs.getString("name").trim()+"회원의 "+(jb.getText().equals("아이디 찾기")?"아이디는 "+rs.getString("id")+"입니다.": "비밀번호는 "+rs.getString("pw")+"입니다."));
				pre.close();
				rs.close();
			} catch (Exception e1) {
				msgErr("생년월일 형식이 맞지 않습니다.");
			}
		}
	}
}
