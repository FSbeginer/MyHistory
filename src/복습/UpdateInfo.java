package 복습;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.BasicStroke;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Random;

import javax.swing.border.MatteBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JTextField;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UpdateInfo extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JTextField jtf;
	private JTextField jtf_1;
	private JTextField jtf_2;
	private JLabel jl_5;
	private JButton jb;
	private JButton jb_1;
	File f = new File("./datafiles/회원/" + uno + ".jpg");

	public UpdateInfo() {
		setTitle("\uC815\uBCF4\uC218\uC815");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("\uC815\uBCF4\uC218\uC815");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 18));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 434, 49);
		contentPane.add(jl);

		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 35, 35));
		jl_1.setBounds(137, 10, 37, 35);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC544\uC774\uB514");
		jl_2.setBounds(12, 80, 114, 29);
		contentPane.add(jl_2);

		jl_3 = new JLabel("\uD328\uC2A4\uC6CC\uB4DC");
		jl_3.setBounds(12, 122, 114, 29);
		contentPane.add(jl_3);

		jl_4 = new JLabel("\uB2C9\uB124\uC784");
		jl_4.setBounds(12, 168, 114, 29);
		contentPane.add(jl_4);

		jtf = new JTextField();
		jtf.setEditable(false);
		jtf.setBounds(136, 80, 148, 29);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(137, 126, 148, 29);
		contentPane.add(jtf_1);

		jtf_2 = new JTextField();
		jtf_2.setEditable(false);
		jtf_2.setColumns(10);
		jtf_2.setBounds(137, 168, 148, 29);
		contentPane.add(jtf_2);

		jl_5 = new JLabel("") {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2d = (Graphics2D) g;
				g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				Ellipse2D clip = new Ellipse2D.Double(0, 0, 75, 80);

				g2d.setClip(clip);
				try {
					g2d.drawImage(ImageIO.read(f), 0, 0, 75, 80, this);
				} catch (IOException e) {
					e.printStackTrace();
				}
				g2d.setClip(null);
				g2d.setColor(Color.BLUE);
				g2d.setStroke(new BasicStroke(2));
				g2d.draw(clip);

			}
		};
		jl_5.addMouseListener(new Jl_5MouseListener());
		jl_5.setBounds(316, 80, 93, 88);
		contentPane.add(jl_5);

		jb = new JButton("\uB2C9\uB124\uC784 \uBCC0\uACBD");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(312, 178, 97, 23);
		contentPane.add(jb);

		jb_1 = new JButton("\uC815\uBCF4\uC218\uC815");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(12, 216, 410, 35);
		contentPane.add(jb_1);

		setButton(contentPane);
		load();
		showPage();
	}

	private void load() {
		jtf.setText(uid);
		jtf_1.setText(upw);
		jtf_2.setText(unick);
	}

	private class Jl_5MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			JFileChooser chooser = new JFileChooser();
			chooser.setMultiSelectionEnabled(false);
			chooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg"));
			int option = chooser.showOpenDialog(null);
			if (option == JFileChooser.APPROVE_OPTION) {
				f = chooser.getSelectedFile();
				jl_5.repaint();
			}
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			Random r = new Random();
			String nick = "";
			try {
				for (int i = 0; i < 2; i++) {
					var rs = Connect.getRes("select adjective, word from nickname where nno = " + (r.nextInt(149) + 1));
					rs.next();
					nick += (i == 0) ? rs.getString(1) + " " : rs.getString(2) + "_";
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			nick += r.nextInt(9000) + 1000;
			jtf_2.setText(nick);
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var pw = jtf_1.getText();
			if(isEmptyField(jtf_1))
				return;
			if(!pw.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[!@#$%]).*$")||pw.length()< 9||pw.length()>15 ) {
				msgErr("비밀번호 형식이 올바르지 않습니다.");
				return;
			}
			try {
				Connect.execute("update user set pw = '"+jtf_1.getText()+"' where uno = "+uno);
				Connect.execute("update information set nick = '"+jtf_2.getText()+"' where uno = "+uno);
				ImageIO.write(ImageIO.read(f), "jpg", new File("./datafiles/회원/"+uno+".jpg"));
				msgInfo("정보수정이 완료되었습니다.");
			} catch (SQLException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		}
	}
}
