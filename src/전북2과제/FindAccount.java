package 전북2과제;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FindAccount extends BaseFrame {

	private JPanel contentPane;
	private JPanel jp;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JTextField jtf;
	private JTextField jtf_1;
	private JButton jb;
	private JButton jb_1;
	boolean flag;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public FindAccount() {
		setTitle("\uC544\uC774\uB514/\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 649, 374);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);

		contentPane.setLayout(null);

		jp = new JPanel();
		jp.setBackground(new Color(0, 0, 0));
		jp.setBounds(0, 66, 633, 1);
		contentPane.add(jp);

		jl = new JLabel("\uC544\uC774\uB514 / \uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		jl.setFont(new Font("굴림", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(144, 10, 342, 46);
		contentPane.add(jl);

		JRadioButton radioButton = new JRadioButton(" \uC544\uC774\uB514 \uCC3E\uAE30");
		radioButton.setSelected(true);
		radioButton.addActionListener(new RadioButtonActionListener());
		radioButton.setFont(new Font("굴림", Font.PLAIN, 12));
		radioButton.setBackground(new Color(255, 255, 255));
		radioButton.setBounds(114, 95, 121, 23);
		contentPane.add(radioButton);

		JRadioButton radioButton_1 = new JRadioButton(" \uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		radioButton_1.addActionListener(new RadioButton_1ActionListener());
		radioButton_1.setFont(new Font("굴림", Font.PLAIN, 12));
		radioButton_1.setBackground(Color.WHITE);
		radioButton_1.setBounds(387, 95, 121, 23);
		contentPane.add(radioButton_1);

		jl_1 = new JLabel("\uC804\uD654\uBC88\uD638");
		jl_1.setBounds(31, 146, 137, 33);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC0DD\uB144\uC6D4\uC77C");
		jl_2.setBounds(31, 205, 137, 33);
		contentPane.add(jl_2);

		jtf = new JTextField();
		jtf.addKeyListener(new JtfKeyListener());
		jtf.setBounds(180, 146, 328, 33);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(180, 205, 328, 33);
		contentPane.add(jtf_1);

		jb = new JButton("\uBE44\uBC00\uBC88\uD638\uCC3E\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(31, 289, 268, 33);
		contentPane.add(jb);

		jb_1 = new JButton("\uB3CC\uC544\uAC00\uAE30");
		jb_1.setBounds(325, 289, 268, 33);
		contentPane.add(jb_1);

		ButtonGroup group = new ButtonGroup();
		group.add(radioButton);
		group.add(radioButton_1);

		setButton(contentPane);
		Show();

	}

	private class RadioButtonActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jl_2.setText("생년월일");
			jb.setText("아이디 찾기");
			flag = false;
		}
	}

	private class RadioButton_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			jl_2.setText("아이디");
			jb.setText("비밀번호 찾기");
			flag = true;
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (IsEmptyField(jtf, jtf_1)) {
				msgErr("빈칸이 있습니다.");
				return;
			}

			if (!flag && !isValidDate(jtf_1.getText())) {
				msgErr("생년월일 형식이 맞지 않습니다.");
				return;
			}

			String query = "select u.name, u.id, u.pw from user u join information i on i.uno = u.uno where i.phone = ? and "
					+ (flag ? "u.id = ?" : "i.birth = ?");

			try (var pre = Connect.Prepared(query)) {		
				Connect.PreparedSet(pre, jtf.getText(), jtf_1.getText());
				var rs = pre.executeQuery();

				if (!rs.next()) {
					msgErr("존재하지 않는 아이디입니다.");
					return;
				}

				var name = rs.getString("name");
				String msg = name + "회원의 " + (flag ? "비밀번호는 " + rs.getString("pw") : "아이디는 " + rs.getString("id"))
						+ "입니다.";

				msgInfo(msg);
			} catch (SQLException e2) {
				e2.printStackTrace();
			}

		}

		private boolean isValidDate(String text) {
			try {
				LocalDate.parse(text);
				return true;
			} catch (Exception e1) {
				return false;
			}
		}
	}
	private class JtfKeyListener extends KeyAdapter {
		@Override
		public void keyTyped(KeyEvent e) {
			var txt = jtf.getText();
			if(txt.length() == 3 || txt.length() == 8)
				txt += "-";
			jtf.setText(txt);
			
			if(txt.length()+1 == 13)
				jtf_1.requestFocus();
		}
	}
}
