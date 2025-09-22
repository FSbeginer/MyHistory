package Áö¹æ3;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class PanelQuestionList215230 extends JPanel {
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JButton jb;

	/**
	 * Create the panel.
	 */
	public PanelQuestionList215230(ImageIcon img, String name, String title) {
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setSize(215, 230);
		setLayout(null);
		
		jl = new JLabel(name);
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setFont(new Font("¸¼Àº °íµñ", Font.BOLD, 15));
		jl.setBounds(12, 10, 191, 41);
		add(jl);
		
		jl_1 = new JLabel(title);
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jl_1.setBounds(12, 50, 191, 25);
		add(jl_1);
		
		jl_2 = new JLabel(img);
		jl_2.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_2.setBounds(22, 85, 168, 94);
		add(jl_2);
		
		jb = new JButton("\uBB38\uC81C \uD480\uC5B4\uC8FC\uAE30");
		jb.setBounds(81, 197, 109, 23);
		add(jb);
		BF.setGreen(jb);
	}

}
