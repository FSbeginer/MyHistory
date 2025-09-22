package Áö¹æ3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.MatteBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class UserMain extends BF {

	private JPanel contentPane;
	JPanel jp;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JLabel jl_5;
	JLabel jl_6;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UserMain frame = new UserMain();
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
	public UserMain() {
		addWindowListener(new ThisWindowListener());
		setTitle("\uD559\uC0DD \uBA54\uC778");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 631, 421);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jp = new JPanel();
		jp.setBounds(0, 0, 615, 263);
		contentPane.add(jp);
		jp.setLayout(null);
		
		jl = new JLabel("<");
		jl.addMouseListener(new JlMouseListener());
		jl.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 48));
		jl.setForeground(new Color(255, 255, 255));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 57, 263);
		jp.add(jl);
		
		jl_1 = new JLabel(">");
		jl_1.addMouseListener(new Jl_1MouseListener());
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jl_1.setForeground(Color.WHITE);
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 48));
		jl_1.setBounds(558, 0, 57, 263);
		jp.add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.addMouseListener(new Jl_2MouseListener());
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jl_2.setBounds(10, 273, 593, 25);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uC9C8\uBB38 \uB4F1\uB85D");
		jl_3.addMouseListener(new Jl_3MouseListener());
		jl_3.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl_3.setHorizontalAlignment(SwingConstants.CENTER);
		jl_3.setBounds(10, 344, 126, 28);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uB0B4 \uC9C8\uBB38");
		jl_4.addMouseListener(new Jl_4MouseListener());
		jl_4.setHorizontalAlignment(SwingConstants.CENTER);
		jl_4.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl_4.setBounds(172, 344, 126, 28);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("\uBB38\uC81C\uD034\uC988");
		jl_5.addMouseListener(new Jl_5MouseListener());
		jl_5.setHorizontalAlignment(SwingConstants.CENTER);
		jl_5.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl_5.setBounds(325, 344, 126, 28);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("\uC624\uB2F5\uB178\uD2B8");
		jl_6.addMouseListener(new Jl_6MouseListener());
		jl_6.setHorizontalAlignment(SwingConstants.CENTER);
		jl_6.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl_6.setBounds(477, 344, 126, 28);
		contentPane.add(jl_6);
		data();
		threading();
		update();
	}
	@Override
	public void update() {
		try (var rs = res("select count(*) from catalog c join user u using(uno) where explan is null and uno = "+uno)) {
			rs.next();
			jl_2.setText("<html>´ë±âÁßÀÎ Áú¹®: <font color = red>"+rs.getInt(1)+"</font>°³");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private void threading() {
		th = new Thread(new Runnable() {
			@Override
			public void run() {
				while(true) {
					try {
						if(stop) {th.sleep(5000); dir = -jp.getWidth();}
						else th.sleep(1);
					} catch (InterruptedException e) {
						break;
					}
					for (int i = 0; i < jls.length; i++) {
						if(jls[i].getX()+dir<left) jls[i].setLocation(right, 0);
						else if(jls[i].getX()+dir>right) jls[i].setLocation(left, 0);
					}
					for (int i = 0; i < jls.length; i++) {
						jls[i].setLocation(jls[i].getX()+dir, 0);
						if(jls[i].getX()==0) stop = true;
					}
				}
			}
		});
				
		th.start();
	}

	JLabel[] jls = new JLabel[3];
	private void data() {
		for (int i = 0; i < 3; i++) {
			jls[i] = new JLabel(getIcon("main/"+(i+1)+".png", jp.getWidth(), jp.getHeight()));
			jls[i].setSize(jp.getSize());
			jls[i].setLocation(jp.getWidth()*i, 0);
			jp.add(jls[i]);
		}
		left = -jp.getWidth();
		right = jp.getWidth()*2;
	}
	int left, right, dir;
	Thread th;
	boolean stop = true;
	private class JlMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			dir = 1;
			stop = false;
			th.interrupt();
			threading();
		}
	}
	private class Jl_1MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			dir = -1;
			stop = false;
			th.interrupt();
			threading();
		}
	}
	private class Jl_2MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if(e.getClickCount()==2)
				showPage(new MyQuestion(2));
		}
	}
	private class Jl_4MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			showPage(new MyQuestion(0));
		}
	}
	private class Jl_6MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			showPage(new Note());
		}
	}
	private class Jl_3MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			showPage(new QuestionRes());
		}
	}
	private class Jl_5MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			showPage(new Quiz());
		}
	}
	private class ThisWindowListener extends WindowAdapter {
		@Override
		public void windowClosed(WindowEvent e) {
			msgInfo("·Î±×¾Æ¿ô µÇ¾ú½À´Ï´Ù.");
			th.interrupt();
		}
	}
}
