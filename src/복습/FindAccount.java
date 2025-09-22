package 복습;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import java.awt.Font;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.time.LocalDate;

public class FindAccount extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JTextField jtf;
	private JTextField jtf_1;
	private JButton jb;
	private JButton jb_1;
	private AbstractButton radioButton;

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
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("\uC544\uC774\uB514/\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 14));
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 434, 51);
		contentPane.add(jl);

		radioButton = new JRadioButton("\uC544\uC774\uB514 \uCC3E\uAE30");
		radioButton.addActionListener(new RadioButtonActionListener());
		radioButton.setBackground(new Color(255, 255, 255));
		radioButton.setBounds(43, 57, 121, 23);
		contentPane.add(radioButton);

		JRadioButton radioButton_1 = new JRadioButton("\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		radioButton_1.addActionListener(new RadioButton_1ActionListener());
		radioButton_1.setBackground(Color.WHITE);
		radioButton_1.setBounds(250, 57, 121, 23);
		contentPane.add(radioButton_1);

		jl_1 = new JLabel("\uC804\uD654\uBC88\uD638");
		jl_1.setBounds(12, 96, 149, 30);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC0DD\uB144\uC6D4\uC77C");
		jl_2.setBounds(15, 138, 149, 30);
		contentPane.add(jl_2);

		jtf = new JTextField();
		jtf.addKeyListener(new JtfKeyListener());
		jtf.setBounds(126, 101, 233, 25);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(126, 143, 233, 25);
		contentPane.add(jtf_1);

		jb = new JButton("\uC544\uC774\uB514 \uCC3E\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(12, 216, 183, 23);
		contentPane.add(jb);

		jb_1 = new JButton("\uB3CC\uC544\uAC00\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(239, 216, 183, 23);
		contentPane.add(jb_1);

		ButtonGroup bg = new ButtonGroup();
		bg.add(radioButton_1);
		bg.add(radioButton);
		radioButton.setSelected(true);

		setButton(contentPane);
		showPage();

	}

	private class RadioButtonActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jl_2.setText("생년월일");
			jb.setText("아이디 찾기");
		}
	}

	private class RadioButton_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jl_2.setText("아이디");
			jb.setText("비밀번호 찾기");
		}
	}

	private class JtfKeyListener extends KeyAdapter {
		@Override
		public void keyReleased(KeyEvent e) {
			var txt = jtf.getText();
			if (txt.length() == 11) {
				jtf.setText(txt.replaceAll("^(\\d{3})(\\d{4})(\\d{4})", "$1-$2-$3"));
				jtf_1.requestFocus();
			}
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (isEmptyField(jtf, jtf_1))
				return;
			if (radioButton.isSelected()) {
				try {
					LocalDate.parse(jtf_1.getText());
				} catch (Exception e2) {
					msgErr("생년월일 형식이 맞지 않습니다.");
					return;
				}
			}
			String sql = "select i.phone, u.id, u.pw, u.name from user u join information i using(uno) where i.phone = '"
					+ jtf.getText() + "' and " + (radioButton.isSelected() ? "i.birth = '" + jtf_1.getText() + "'"
							: "u.id = '" + jtf_1.getText() + "'");
			try (var rs = Connect.getRes(sql)) {
				if(!rs.next()) {
					msgErr("존재하지 않는 아이디입니다.");
					return;
				}
				msgInfo(rs.getString("name").trim()+" 회원의 비밀번호는 "+ (radioButton.isSelected()? rs.getString("id") : rs.getString("pw"))+"입니다.");
				
			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			FindAccount.this.dispose();
		}
	}
}
