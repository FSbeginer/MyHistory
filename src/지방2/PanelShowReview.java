package 지방2;

import javax.swing.JPanel;
import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Color;

public class PanelShowReview extends JPanel {
	JLabel jl;
	JPanel jp;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;

	/**
	 * Create the panel.
	 */
	public PanelShowReview(ImageIcon img, String name, String star, String content) {
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		jl = new JLabel(img);
		jl.setPreferredSize(new Dimension(80, 80));
		add(jl, BorderLayout.WEST);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		add(jp, BorderLayout.CENTER);
		jp.setLayout(new GridLayout(0, 1, 0, 0));
		
		jl_1 = new JLabel(name);
		jp.add(jl_1);
		
		jl_2 = new JLabel("평점:"+star+"점");
		jp.add(jl_2);
		
		jl_3 = new JLabel(content);
		jp.add(jl_3);

	}

}
