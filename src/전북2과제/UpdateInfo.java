package 전북2과제;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.MatteBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.FontUIResource;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UpdateInfo extends BaseFrame {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JButton jb;
	private JButton jb_1;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel jl_6;
	private JTextField jtf;
	private JTextField jtf_1;
	private JTextField jtf_2;
	File f = new File("./datafiles/회원/" + no + ".jpg");
	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public UpdateInfo() {
		FontUI.SetDefaultFont(new FontUIResource("맑은 고딕", Font.BOLD, 13));
		setTitle("\uC815\uBCF4\uC218\uC815");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 604, 395);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("");
		jl.setBorder(new MatteBorder(2, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl.setBounds(0, 73, 588, 8);
		contentPane.add(jl);

		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 40, 40));
		jl_1.setBounds(174, 24, 57, 39);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC815\uBCF4\uC218\uC815");
		jl_2.setFont(new Font("맑은 고딕", Font.PLAIN, 24));
		jl_2.setBounds(243, 24, 102, 39);
		contentPane.add(jl_2);

		jb = new JButton("\uC815\uBCF4\uC218\uC815");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(25, 289, 527, 44);
		contentPane.add(jb);

		jb_1 = new JButton("\uB2C9\uB124\uC784 \uBCC0\uACBD");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(363, 248, 145, 31);
		contentPane.add(jb_1);
		setButton(contentPane);

		jl_3 = new JLabel("\uC0AC\uC9C4 \uD45C\uAE30") {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D) g;
				Ellipse2D circle = new Ellipse2D.Double(0, 0, 120, 140);
				g2.clip(circle);
				try {
					g2.drawImage(ImageIO.read(f), 0, 0, 120, 140, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		};
		jl_3.addMouseListener(new Jl_3MouseListener());
		jl_3.setBounds(374, 91, 134, 147);
		contentPane.add(jl_3);

		jl_4 = new JLabel("\uC544\uC774\uB514");
		jl_4.setBounds(26, 115, 77, 24);
		contentPane.add(jl_4);

		jl_5 = new JLabel("\uD328\uC2A4\uC6CC\uB4DC");
		jl_5.setBounds(25, 175, 77, 24);
		contentPane.add(jl_5);

		jl_6 = new JLabel("\uB2C9\uB124\uC784");
		jl_6.setBounds(25, 230, 77, 24);
		contentPane.add(jl_6);

		jtf = new JTextField();
		jtf.setEditable(false);
		jtf.setBounds(115, 117, 230, 22);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(114, 177, 231, 22);
		contentPane.add(jtf_1);

		jtf_2 = new JTextField();
		jtf_2.setEditable(false);
		jtf_2.setColumns(10);
		jtf_2.setBounds(114, 232, 231, 22);
		contentPane.add(jtf_2);

		setUI();
		Show();
	}

	private void setUI() {
		String sql = "select u.id, u.pw, i.nick from user u, information i where u.uno = i.uno";
		try (var pre = Connect.Prepared(sql)) {
			try (var rs = pre.executeQuery()) {
				rs.next();
				jtf.setText(rs.getString("id"));
				jtf_1.setText(rs.getString("pw"));
				jtf_2.setText(rs.getString("nick"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			try {
				Random r = new Random();
				String nick = "";
				for (int i = 1; i <= 2; i++) {
					var rs = Connect.stmt.executeQuery("select * from nickname where nno = " + (r.nextInt(149) + 1));
					rs.next();
					nick += rs.getString(i+1) + (i==2? "_" : " ");
				}
				nick += ranNO();
				jtf_2.setText(nick);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}

		private String ranNO() {
			Random r = new Random();
			int rno = r.nextInt(9000)+1000;
			boolean exist = false;
			try {
				var rs = Connect.stmt.executeQuery("select right(nick, 4) from information");
				while(rs.next()) {
					int n = rs.getInt(1);
					if(n == rno) {
						exist = true;
						break;
					}
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
			if(!exist)
				return rno+"";
			else
				return ranNO();
		}
	}
	private class Jl_3MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			JFileChooser chooser = new JFileChooser();
			chooser.setMultiSelectionEnabled(false);
			chooser.setFileFilter(new FileNameExtensionFilter("ImageFiles", "jpg", "jpeg"));
			int option = chooser.showOpenDialog(null);
			if(option == JFileChooser.APPROVE_OPTION) {
				f = chooser.getSelectedFile();
				jl_3.repaint();
			}
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			String pw = jtf_1.getText();
			if(IsEmptyField(jtf_1)) {
				msgErr("빈칸이 존재합니다.");
				return;
			}
			if(!pw.matches("^(?=.*[a-z])(?=.*[!@#$%])(?=.*[0-9]).*$")) {
				msgErr("비밀번호 형식이 올바르지 않습니다2222.");
				return;
			}
			if(pw.length()<9 || pw.length() > 15) {
				msgErr("비밀번호 형식이 올바르지 않습니다.");
				return;
			}
			
			try {
				Connect.stmt.execute("update user set pw = '"+pw+"' where uno = " + no);
				Connect.stmt.execute("update information set nick = '"+jtf_2.getText()+"' where uno = " + no);
				ImageIO.write(ImageIO.read(f), "jpg", new File("./datafiles/회원/" + no + ".jpg"));
				msgInfo("정보수정이 완료되었습니다.");
				UpdateInfo.this.dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			
		}
	}
}
