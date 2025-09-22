package Áö¹æ2;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.GridLayout;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelSizebutton extends JPanel {
	JButton jb;
	JPanel jp;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;

	/**
	 * Create the panel.
	 */
	int max;
	public PanelSizebutton(String size, int max) {
		this.max =max;
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		jb = new JButton(size.toUpperCase());
		jb.addActionListener(new JbActionListener());
		add(jb, BorderLayout.CENTER);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		add(jp, BorderLayout.SOUTH);
		jp.setLayout(new GridLayout(0, 3, 0, 0));
		
		jl = new JLabel("-");
		jl.setEnabled(false);
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl);
		
		jl_1 = new JLabel("0");
		jl_1.setEnabled(false);
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_1);
		
		jl_2 = new JLabel("+");
		jl_2.setEnabled(false);
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_2);
		BF.setWhites(jb);
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			BF.setBlues(jb);
			jl.setEnabled(true);
			jl_1.setEnabled(true);
			jl_2.setEnabled(true);
		}
	}
}
