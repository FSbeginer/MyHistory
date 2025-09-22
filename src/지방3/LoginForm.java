package 지방3;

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
	JLabel jl_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginForm frame = new LoginForm();
					fs.add(frame);
					frame.setLocationRelativeTo(null);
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
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 259);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("Question");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 434, 59);
		contentPane.add(jl);
		
		jl_1 = new JLabel("ID");
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jl_1.setFont(new Font("맑은 고딕", Font.BOLD, 14));
		jl_1.setBounds(10, 81, 65, 32);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("PW");
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jl_2.setFont(new Font("맑은 고딕", Font.BOLD, 14));
		jl_2.setBounds(10, 135, 65, 32);
		contentPane.add(jl_2);
		
		jtf = new JTextField();
		jtf.setBounds(69, 84, 218, 32);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(69, 138, 218, 32);
		contentPane.add(jtf_1);
		
		jb = new JButton("\uB85C\uADF8\uC778");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(325, 81, 97, 90);
		contentPane.add(jb);
		
		jl_3 = new JLabel("New label");
		jl_3.setForeground(new Color(255, 0, 0));
		jl_3.setBounds(69, 177, 284, 33);
		jl_3.setVisible(false);
		contentPane.add(jl_3);
		
		setGreen(jb);
		
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var id = jtf.getText();
			var pw = jtf_1.getText();
			if(id.isBlank()||pw.isBlank()) {
				jl_3.setText("<html><u>빈칸이 있습니다.");
				jl_3.setVisible(true);
				return;
			}
			if(id.equals("admin")&&pw.equals("1234")) {
				msgInfo("관리자님 환영합니다.");
				showPage(new AdminForm());
				reset();
				return;
			}
			
			try {
				var pre = pre("select * from (select uno, id, pw, name, 1 as kind from user union all select tno, id, pw, name, 2 from teacher) sub where id = ?");
				preSet(pre, id);
				var rs = pre.executeQuery();
				if(!rs.next()) {
					jl_3.setText("<html><u>존재하지 않는 회원입니다.");
					jl_3.setVisible(true);
					return;
				}
				if(!rs.getString("pw").equals(pw)) {
					jl_3.setText("<html><u>비밀번호가 일치하지 않습니다.");
					jl_3.setVisible(true);
					return;
				}
				
				uno = rs.getInt("uno");
				if(rs.getInt("kind")==1) {
					msgInfo(rs.getString("name")+" 학생님 환영합니다.");
					showPage(new UserMain());
				}
				else {
					msgInfo(rs.getString("name")+" 선생님 환영합니다.");
					showPage(new TeacherMain());
				}
				reset();
				
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}

		private void reset() {
			jtf.setText("");
			jtf_1.setText("");
			jl_3.setVisible(false);
		}
	}
}
 