package Test_3_50;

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
import java.io.IOException;
import java.sql.SQLException;
import java.util.Random;

import javax.swing.border.MatteBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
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
	private JButton jb;
	private JTextField jtf;
	private JTextField jtf_1;
	private JTextField jtf_2;
	private JLabel jl_5;
	private JButton jb_1;
	File f = new File("./datafiles/È¸¿ø/"+uno+".jpg");
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateInfo frame = new UpdateInfo();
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
	public UpdateInfo() {
		setTitle("\uC815\uBCF4\uC218\uC815");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 559, 315);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uC815\uBCF4\uC218\uC815");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 543, 52);
		contentPane.add(jl);
		
		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 30, 30));
		jl_1.setBounds(184, 0, 44, 42);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uC544\uC774\uB514");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_2.setBounds(12, 80, 118, 31);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uD328\uC2A4\uC6CC\uB4DC");
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_3.setBounds(12, 134, 118, 31);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uB2C9\uB124\uC784");
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_4.setBounds(12, 188, 118, 31);
		contentPane.add(jl_4);
		
		jb = new JButton("\uC815\uBCF4\uC218\uC815");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 14));
		jb.setBounds(12, 238, 519, 31);
		contentPane.add(jb);
		
		jtf = new JTextField();
		jtf.setEditable(false);
		jtf.setBounds(146, 80, 198, 31);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(146, 134, 198, 31);
		contentPane.add(jtf_1);
		
		jtf_2 = new JTextField();
		jtf_2.setEditable(false);
		jtf_2.setColumns(10);
		jtf_2.setBounds(146, 188, 198, 31);
		contentPane.add(jtf_2);
		
		jl_5 = new JLabel("") {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2 = (Graphics2D) g;
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				
				Ellipse2D circle = new Ellipse2D.Double(0, 0, 89, 98);
				g2.setClip(circle);
				try {
					g2.drawImage(ImageIO.read(f), 0, 0, 89, 98, jl_5);
				} catch (IOException e) {
					e.printStackTrace();
				}
				g2.setClip(null);
				g2.setStroke(new BasicStroke(1));
				g2.setColor(Color.blue);
				g2.drawOval(0, 0, 89, 98);
			}
		};
		jl_5.addMouseListener(new Jl_5MouseListener());
		jl_5.setBounds(396, 80, 89, 98);
		contentPane.add(jl_5);
		
		jb_1 = new JButton("\uB2C9\uB124\uC784 \uBCC0\uACBD");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 14));
		jb_1.setBounds(374, 192, 134, 27);
		contentPane.add(jb_1);
		setButton(contentPane);
		
		load();
	}

	private void load() {
		jtf.setText(uid);
		jtf_1.setText(upw);
		jtf_2.setText(unick);
	}

	private class Jl_5MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==2) {
				JFileChooser jfc = new JFileChooser();
				FileNameExtensionFilter filter = new FileNameExtensionFilter("Image Files", "jpg", "jpeg");
				jfc.setMultiSelectionEnabled(false);
				jfc.setFileFilter(filter);
				if(jfc.showOpenDialog(null)==JFileChooser.APPROVE_OPTION) {
					f = jfc.getSelectedFile();
					jl_5.repaint();
				}
			}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			String nick = "";
			Random r = new Random();
			for (int i = 0; i < 2; i++) {
				try {
					var rs = Connect.res("select * from nickname where nno = "+(r.nextInt(149)+1));
					rs.next();
					nick += i==0? rs.getString("adjective")+" ":rs.getString("word")+"_";
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
			nick += r.nextInt(9000)+1000;
			jtf_2.setText(nick);
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(isEmpty(jtf,jtf_1,jtf_2))
				return;
			var pw = jtf_1.getText();
			if(!pw.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[!@#$%]).*$")||pw.length()<9||pw.length()>15) {
				msgErr("ºñ¹Ð¹øÈ£ Çü½ÄÀÌ ¿Ã¹Ù¸£Áö ¾Ê½À´Ï´Ù.");
				return;
			}
			
			try (var pre = Connect.pre("update user set pw = ? where uno = ?")) {
				Connect.preSet(pre, pw, uno);
				Connect.execute("update information set nick = '"+jtf_2.getText()+"' where uno = "+uno);
				ImageIO.write(ImageIO.read(f), "jpg", new File("./datafiles/È¸¿ø/"+uno+".jpg"));
				upw = pw;
				unick = jtf_2.getText();
				msgInfo("Á¤º¸¼öÁ¤ÀÌ ¿Ï·áµÇ¾ú½À´Ï´Ù.");
				UpdateInfo.this.dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			
		}
	}
}
