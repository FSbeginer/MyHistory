package Test;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.SQLException;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Login extends BF {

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
					Login frame = new Login();
					frames.add(frame);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Login() {
		setTitle("login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 251, 304);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("LOGIN");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 0, 211, 41);
		contentPane.add(jl);
		
		jl_1 = new JLabel("ID :");
		jl_1.setFont(new Font("맑은 고딕", Font.BOLD, 11));
		jl_1.setBounds(12, 51, 57, 15);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("PW :");
		jl_2.setFont(new Font("맑은 고딕", Font.BOLD, 11));
		jl_2.setBounds(12, 103, 57, 15);
		contentPane.add(jl_2);
		
		jtf = new JTextField();
		jtf.addFocusListener(new JtfFocusListener());
		jtf.setBounds(75, 44, 148, 30);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.addFocusListener(new Jtf_1FocusListener());
		jtf_1.setColumns(10);
		jtf_1.setBounds(75, 96, 148, 30);
		contentPane.add(jtf_1);
		
		jb = new JButton("Login");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
		jb.setBounds(12, 169, 211, 30);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uC544\uC774\uB514 / \uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("맑은 고딕", Font.PLAIN, 11));
		jb_1.setBounds(12, 220, 211, 30);
		contentPane.add(jb_1);
		
		setLocationRelativeTo(null);
		setButton(contentPane);
		setVisible(true);
		requestFocus();
	}
	private class JtfFocusListener extends FocusAdapter {
		@Override
		public void focusGained(FocusEvent e) {
			jtf.setBorder(new CompoundBorder(new LineBorder(Color.gray), new MatteBorder(0, 0, 1, 0, Color.blue)));
		}
		@Override
		public void focusLost(FocusEvent e) {
			jtf.setBorder(new LineBorder(Color.gray));
		}
	}
	private class Jtf_1FocusListener extends FocusAdapter {
		@Override
		public void focusGained(FocusEvent e) {
			jtf_1.setBorder(new CompoundBorder(new LineBorder(Color.gray), new MatteBorder(0, 0, 1, 0, Color.blue)));
		}
		@Override
		public void focusLost(FocusEvent e) {
			jtf_1.setBorder(new LineBorder(Color.gray));
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new FindAccount());
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(isEmpty(jtf, jtf_1))
				return;
			try (var pre = Connect.pre("select * from (select uno, id, pw, name, 1 as kind from user u union all select *, 2 as kind from admin a) as sub join information i using(uno) where id = ? and pw = ?")) {
				Connect.preSet(pre, jtf.getText(), jtf_1.getText());
				var rs = pre.executeQuery();
				if(!rs.next()) {
					msgErr("존재하지 않는 회원입니다.");
					rs.close();
					return;
				}
				uno = rs.getInt("uno");
				uname = rs.getString("name").trim();
				unick = rs.getString("nick").trim();
				uid = rs.getString("id").trim();
				upw = rs.getString("pw").trim();
				if(rs.getInt("kind")==2) {
					msgInfo("관리자로 로그인하였습니다.");
					rs.close();
					showPage(new AdminMain());
					return;
				}
				
				msgInfo(unick+"으로 로그인하였습니다.");
				npay = notpay(uno);
				if(npay!=0) {
					msgErr("미 납부 내역이 "+npay+"건 있습니다.");
				}
				showPage(new UserMain());
				
				
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
