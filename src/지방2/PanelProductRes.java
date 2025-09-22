package Áö¹æ2;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;

public class PanelProductRes extends JPanel {
	JLabel jl;
	JLabel jl_1;
	JPanel jp;
	JLabel jl_down;
	JLabel jl_up;

	/**
	 * Create the panel.
	 */
	public PanelProductRes(String size) {
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		jl = new JLabel(size.toUpperCase()+"        ");
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		add(jl, BorderLayout.NORTH);
		
		jl_1 = new JLabel("0");
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 12));
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		add(jl_1, BorderLayout.CENTER);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		add(jp, BorderLayout.EAST);
		jp.setLayout(new GridLayout(0, 1, 0, 0));
		
		jl_up = new JLabel("\u25B2");
		jl_up.setPreferredSize(new Dimension(20, 20));
		jl_up.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_up);
		
		jl_down = new JLabel("\u25BC");
		jl_down.setPreferredSize(new Dimension(20, 20));
		jl_down.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_down);

	}

}
