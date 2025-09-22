import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import javax.swing.border.MatteBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.border.LineBorder;

public class AdminMain extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JPanel jp;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel dummy;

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
		setTitle("\uAD00\uB9AC\uC790");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 757, 442);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("ADMIN MAIN");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 741, 59);
		contentPane.add(jl);

		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 30, 30));
		jl_1.setBounds(248, 10, 46, 34);
		contentPane.add(jl_1);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(36, 92, 670, 238);
		contentPane.add(jp);
		jp.setLayout(null);

		dummy = new JLabel("New label");
		dummy.setVisible(false);
		dummy.setBorder(new LineBorder(new Color(255, 0, 0)));
		dummy.setBounds(0, 0, 200, 238);
		jp.add(dummy);

		jl_2 = new JLabel("<");
		jl_2.addMouseListener(new Jl_2MouseListener());
		jl_2.setBounds(12, 185, 24, 45);
		contentPane.add(jl_2);

		jl_3 = new JLabel(">");
		jl_3.addMouseListener(new Jl_3MouseListener());
		jl_3.setBounds(717, 185, 24, 45);
		contentPane.add(jl_3);

		jl_4 = new JLabel("New label");
		jl_4.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_4.setBounds(549, 378, 180, 15);
		contentPane.add(jl_4);

		jl_5 = new JLabel("\uC804\uCCB4\uB85C \uBCF4\uAE30 \u2192");
		jl_5.setBounds(640, 69, 89, 15);
		contentPane.add(jl_5);

		load();
	}

	ArrayList<AdminPanel> list = new ArrayList<>();
	private int gap;

	private void load() {
		int width = dummy.getSize().width;
		gap = jp.getWidth() % width / 2;

		for (int i = 0; i < 5; i++) {
			AdminPanel label = new AdminPanel();
			label.setBorder(new LineBorder(Color.BLACK));
			label.setSize(dummy.getSize());
			label.setLocation(dummy.getX() + (gap + width) * i, dummy.getY());
			jp.add(label);
			list.add(label);
		}
		jlEnable();
	}

	private void jlEnable() {
		if (list.get((list.size() / 3)*3).getX() == dummy.getX()) {
			jl_3.setEnabled(false);
		}
		if (list.get(0).getX() == dummy.getX()) {
			jl_2.setEnabled(false);
		}
	}

	Thread th;

	private void slide(int i) {
		if (th != null && th.isAlive()) {
			return;
		}
		th = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					int roop = jp.getWidth()+gap;
					while (roop-- > 0) {
						SwingUtilities.invokeLater(() -> {
							for (AdminPanel label : list) {
								label.setLocation(label.getX() + i, label.getY());
							}
						});
						Thread.sleep(1);
					}
					jl_2.setEnabled(true);
					jl_3.setEnabled(true);
					jlEnable();
					
				} catch (InterruptedException e) {
				}
			}
		});
		th.start();

	}

	private class Jl_2MouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			if (jl_2.isEnabled())
				slide(1);
		}

	}

	private class Jl_3MouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			if (jl_3.isEnabled())
				slide(-1);
		}
	}
}
