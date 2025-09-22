package 전북2과제;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;

import java.awt.Color;
import java.awt.SystemColor;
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

public class LoginForm extends BaseFrame {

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
					frames.add(new LoginForm());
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
		setTitle("login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 300, 329);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.window);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("LOGIN");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(76, 10, 165, 38);
		contentPane.add(jl);
		
		jl_1 = new JLabel("ID: ");
		jl_1.setFont(new Font("맑은 고딕", Font.BOLD, 12));
		jl_1.setBounds(12, 73, 45, 15);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("PW:");
		jl_2.setFont(new Font("맑은 고딕", Font.BOLD, 12));
		jl_2.setBounds(12, 141, 45, 15);
		contentPane.add(jl_2);
		
		jtf = new JTextField();
		jtf.addFocusListener(new JtfFocusListener());
		jtf.setBounds(69, 72, 176, 21);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.addFocusListener(new Jtf_1FocusListener());
		jtf_1.setBounds(69, 140, 176, 21);
		contentPane.add(jtf_1);
		jtf_1.setColumns(10);
		
		jb = new JButton("Login");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(28, 191, 233, 38);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uC544\uC774\uB514/\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(28, 235, 233, 38);
		contentPane.add(jb_1);
		
		setButton(contentPane);
		Show();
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
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var id = jtf.getText();
			var pw = jtf_1.getText();
			if(IsEmptyField(jtf, jtf_1)) {
				msgErr("빈칸이 있습니다.");
				return;
			}
			
			String query = "select * from (SELECT uno as no, id, pw, name, 1 as kind FROM user union select *, 2 as kind from admin) as sub where id = ? and pw = ?";
			
			try(var pre = Connect.Prepared(query)){
				Connect.PreparedSet(pre, id, pw);
				
				var info= pre.executeQuery();
				
				if(!info.next()) {
					msgErr("존재하지 않는 회원입니다.");
					return;
				}
				uId = id;
				uName = info.getString("name");
				no = info.getInt("no");
				
				if(info.getInt("kind")==2) {
					msgInfo(uName + " 관리자로 로그인하였습니다.");
					Show(new AdminMain());
					ClearTxt();
					return;
				}
				
				var nick = Connect.stmt.executeQuery("select nick from information where uno =" + no);
				nick.next();
				
				msgInfo(nick.getString(1)+"으로 로그인 하였습니다.");
				var dunning = Connect.stmt.executeQuery("select count(*) from notpay n join purchase p using(pno) where uno = "+no+" and whether = 0");
				
				if(dunning.next()) {
					msgErr("미 납부 내역이 "+ dunning.getInt(1)+"건 있습니다.");
				}
				
				Show(new UserMain());
				ClearTxt();
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		private void ClearTxt() {
			jtf.setText("");
			jtf_1.setText("");
		}
	}
	
	
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			frames.add(new FindAccount());
		}
	}
}
