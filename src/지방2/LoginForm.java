package Áö¹æ2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class LoginForm extends BF {

	private JPanel contentPane;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JTextField jtf;
	JTextField jtf_1;
	JButton jb;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginForm frame = new LoginForm();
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
	public LoginForm() {
		setTitle("\uB85C\uADF8\uC778");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 395, 204);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uB85C\uADF8\uC778");
		jl.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 10, 355, 33);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uC544\uC774\uB514");
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_1.setBounds(12, 63, 73, 33);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uBE44\uBC00\uBC88\uD638");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_2.setBounds(12, 112, 73, 33);
		contentPane.add(jl_2);
		
		jtf = new JTextField();
		jtf.setBounds(99, 65, 190, 33);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(99, 114, 190, 33);
		contentPane.add(jtf_1);
		
		jb = new JButton("\uB85C\uADF8\uC778");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(301, 58, 73, 87);
		contentPane.add(jb);
		setBlues(jb);
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var id = jtf.getText();
			var pw = jtf_1.getText();
			if(id.isBlank()||pw.isBlank()) {
				msgErr("ºóÄ­ÀÌ ÀÖ½À´Ï´Ù.");
				return;
			}
			try {
				var pre = pre("select * from user where u_id = ? and u_pw = ?");
				preSet(pre, id, pw);
				var rs = pre.executeQuery();
				if(!rs.next()) {
					msgErr("¾ÆÀÌµð ¶Ç´Â ºñ¹Ð¹øÈ£¸¦ È®ÀÎÇØÁÖ¼¼¿ä.");
				}
				else {
					uno = rs.getInt("u_no");
					msgInfo(rs.getString("u_name")+"´Ô È¯¿µÇÕ´Ï´Ù.");
					dispose();
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
