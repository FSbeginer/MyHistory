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
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.SQLException;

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
	public Login() {
		setTitle("login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 252, 314);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("LOGIN");
		jl.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 236, 37);
		contentPane.add(jl);

		jl_1 = new JLabel("ID:");
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_1.setBounds(10, 47, 57, 15);
		contentPane.add(jl_1);

		jl_2 = new JLabel("PW:");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_2.setBounds(10, 87, 57, 15);
		contentPane.add(jl_2);

		jtf = new JTextField();
		jtf.addFocusListener(new JtfFocusListener());
		jtf.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 12));
		jtf.setBounds(80, 44, 133, 21);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.addFocusListener(new Jtf_1FocusListener());
		jtf_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 12));
		jtf_1.setColumns(10);
		jtf_1.setBounds(79, 84, 133, 21);
		contentPane.add(jtf_1);

		jb = new JButton("Login");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 12));
		jb.setBounds(12, 157, 212, 37);
		contentPane.add(jb);

		jb_1 = new JButton("\uC544\uC774\uB514/\uBE44\uBC00\uBC88\uD638 \uCC3E\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 12));
		jb_1.setBounds(10, 204, 212, 37);
		contentPane.add(jb_1);

		setLocationRelativeTo(null);
		setButton(contentPane);
		setVisible(true);
		requestFocus();

	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			showPage(new FindAccount());
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (isEmpty(jtf, jtf_1))
				return;
			try (var pre = Connect.pre(
					"select * from (select uno, id, pw, name, 1 as kind from user union select *, 2 as kind from admin) as sub join information using(uno) where id = ? and pw = ?")) {
				Connect.preSet(pre, jtf.getText(), jtf_1.getText());
				var rs = pre.executeQuery();
				if(!rs.next()) {
					msgErr("Á¸ÀçÇÏÁö ¾Ê´Â È¸¿øÀÔ´Ï´Ù.");
					rs.close();
					return;
				}
				uno = rs.getInt("uno");
				uid = rs.getString("id").trim();
				upw = rs.getString("pw").trim();
				uname = rs.getString("name").trim();
				unick = rs.getString("nick").trim();
				if(rs.getInt("kind")==2) {
					msgInfo("°ü¸®ÀÚ·Î ·Î±×ÀÎÇÏ¿´½À´Ï´Ù.");
					showPage(new AdminMain());
					rs.close();
					return;
				}
				msgInfo(unick+"À¸·Î ·Î±×ÀÎÇÏ¿´½À´Ï´Ù.");
				npay = notpay(uno);
				if(npay != 0)
					msgErr("¹Ì ³³ºÎ ³»¿ªÀÌ "+npay+"°ÇÀÌ ÀÖ½À´Ï´Ù.");
				showPage(new UserMain());
				rs.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		}
	}

	private class JtfFocusListener extends FocusAdapter {
		@Override
		public void focusGained(FocusEvent e) {
			jtf.setBorder(new CompoundBorder(new LineBorder(Color.gray), new MatteBorder(0, 0, 1, 0, Color.blue)));
		}

		@Override
		public void focusLost(FocusEvent e) {
			jtf.setBorder(new LineBorder(Color.GRAY));
		}
	}

	private class Jtf_1FocusListener extends FocusAdapter {
		@Override
		public void focusGained(FocusEvent e) {
			jtf_1.setBorder(new CompoundBorder(new LineBorder(Color.gray), new MatteBorder(0, 0, 1, 0, Color.blue)));
		}

		@Override
		public void focusLost(FocusEvent e) {
			jtf_1.setBorder(new LineBorder(Color.GRAY));
		}
	}
}
