package ¡ˆπÊ2;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.GridLayout;
import javax.swing.SwingConstants;
import java.awt.Dimension;
import java.awt.Font;

public class Panel√Ê¿¸ extends JPanel {
	JLabel jl;
	JPanel jp;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;

	/**
	 * Create the panel.
	 */
	public Panel√Ê¿¸(ImageIcon img) {
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		jl = new JLabel(img);
		add(jl, BorderLayout.CENTER);
		
		jp = new JPanel();
		jp.setPreferredSize(new Dimension(80, 80));
		jp.setBackground(new Color(255, 255, 255));
		add(jp, BorderLayout.SOUTH);
		jp.setLayout(new GridLayout(1, 0, 0, 0));
		
		jl_1 = new JLabel("-");
		jl_1.setFont(new Font("∏º¿∫ ∞ÌµÒ", Font.BOLD, 15));
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_1);
		
		jl_2 = new JLabel("0");
		jl_2.setFont(new Font("∏º¿∫ ∞ÌµÒ", Font.BOLD, 15));
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_2);
		
		jl_3 = new JLabel("+");
		jl_3.setFont(new Font("∏º¿∫ ∞ÌµÒ", Font.BOLD, 15));
		jl_3.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_3);

	}

}
