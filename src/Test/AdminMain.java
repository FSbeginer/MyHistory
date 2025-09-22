package Test;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.border.MatteBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowFocusListener;
import java.awt.event.WindowEvent;

public class AdminMain extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JPanel jp;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel dummy;
	public static AdminMain f;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminMain frame = new AdminMain();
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
	public AdminMain() {
		addWindowFocusListener(new ThisWindowFocusListener());
		this.f = this;
		setTitle("\uAD00\uB9AC\uC790");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 744, 436);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("ADMIN MAIN");
		jl.addMouseListener(new JlMouseListener());
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 17));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(223, 0, 259, 59);
		contentPane.add(jl);

		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 30, 30));
		jl_1.setBounds(264, 10, 43, 32);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC804\uCCB4\uB85C \uBCF4\uAE30\u2192");
		jl_2.addMouseListener(new Jl_2MouseListener());
		jl_2.setBounds(635, 65, 81, 20);
		contentPane.add(jl_2);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(29, 100, 672, 241);
		contentPane.add(jp);
		jp.setLayout(null);

		dummy = new JLabel("New label");
		dummy.setVisible(false);
		dummy.setBounds(0, 0, 205, 241);
		jp.add(dummy);

		jl_3 = new JLabel("<");
		jl_3.addMouseListener(new Jl_3MouseListener());
		jl_3.setEnabled(false);
		jl_3.setHorizontalAlignment(SwingConstants.CENTER);
		jl_3.setBounds(0, 203, 28, 32);
		contentPane.add(jl_3);

		jl_4 = new JLabel(">");
		jl_4.addMouseListener(new Jl_4MouseListener());
		jl_4.setHorizontalAlignment(SwingConstants.CENTER);
		jl_4.setBounds(700, 203, 28, 32);
		contentPane.add(jl_4);

		jl_5 = new JLabel("");
		jl_5.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_5.setBounds(556, 372, 145, 15);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("");
		jl_6.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl_6.setBounds(0, 0, 728, 59);
		contentPane.add(jl_6);

		load();
	}

	ArrayList<AdminPanel> aps = new ArrayList<>();
	int gap;

	private void load() {
		aps.clear();
		jp.removeAll();
		gap = (jp.getWidth() % dummy.getWidth()) / 2;
		try (var rs = Connect
				.res("select * from purchase p join notpay n using(pno) where ano = " + uno + " and whether = 0 order by price desc")) {
			int i = 0;
			while (rs.next()) {
				AdminPanel ap = new AdminPanel(rs.getInt("pno"));
				ap.setLocation(dummy.getX() + (gap + dummy.getWidth()) * i, dummy.getY());
				i++;
				aps.add(ap);
				jp.add(ap);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		jp.repaint();
		jp.revalidate();
		jl_5.setText("<html><font color = red>"+aps.size()+"개 남았습니다.");
	}

	public static void dunning(int pno, int uno) {
		try {
			Connect.execute("insert into dunning values(0, " + pno + ", " + uno + ", " + BF.uno + ") ");
			msgInfo("독촉 완료.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class Jl_3MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (jl_3.isEnabled())
				moving(1);
		}

	}

	Thread th;
	private JLabel jl_6;

	private void moving(int i) {
		if (th != null && th.isAlive())
			return;
		th = new Thread(new Runnable() {
			public void run() {
				int time = jp.getWidth() + gap -1;
				while (time-- > 0) {
					for (AdminPanel ap : aps) {
						SwingUtilities.invokeLater(new Runnable() {
							@Override
							public void run() {
								ap.setLocation(ap.getX() + i, ap.getY());
							}
						});
					}
					try {
						th.sleep(1);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					jl_3.setEnabled(true);
					jl_4.setEnabled(true);
					if(aps.get(0).getX()==dummy.getX()) jl_3.setEnabled(false);
					if(aps.get((aps.size()-1)/3*3).getX()==dummy.getX()) jl_4.setEnabled(false);
				}
			}
		});
		th.start();
	}

	private class Jl_4MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if (jl_4.isEnabled())
				moving(-1);
		}
	}
	private class ThisWindowFocusListener implements WindowFocusListener {
		public void windowGainedFocus(WindowEvent e) {
			load();
		}
		public void windowLostFocus(WindowEvent e) {
		}
	}
	private class JlMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			msgInfo("로그아웃 되었습니다.");
			AdminMain.this.dispose();
		}
	}
	private class Jl_2MouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			showPage(new MyUserList());
		}
	}
}
