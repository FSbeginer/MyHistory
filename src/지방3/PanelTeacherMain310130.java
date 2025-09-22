package 지방3;

import javax.swing.JPanel;
import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import java.awt.Font;

public class PanelTeacherMain310130 extends JPanel {
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;

	/**
	 * Create the panel.
	 */
	public PanelTeacherMain310130(ImageIcon img, String title,String name, String grade) {
		setBorder(new MatteBorder(1, 1, 1, 1, (Color) new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setSize(310, 130);
		setLayout(null);
		
		jl = new JLabel(img);
		jl.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl.setBounds(12, 10, 95, 111);
		add(jl);
		
		jl_1 = new JLabel("<html>"+title);
		jl_1.setFont(new Font("굴림", Font.BOLD, 14));
		jl_1.setBounds(119, 10, 179, 39);
		add(jl_1);
		
		jl_2 = new JLabel(name+" 학생");
		jl_2.setBounds(119, 59, 179, 26);
		add(jl_2);
		
		jl_3 = new JLabel("학년: "+grade);
		jl_3.setBounds(119, 95, 179, 26);
		add(jl_3);
	}

}
