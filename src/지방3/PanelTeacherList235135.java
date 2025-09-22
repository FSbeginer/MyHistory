package 지방3;

import javax.swing.JPanel;
import javax.swing.border.LineBorder;
import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class PanelTeacherList235135 extends JPanel {
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JLabel jl_5;

	/**
	 * Create the panel.
	 */
	String tname;
	int tno;
	public PanelTeacherList235135(ImageIcon img, String name, String uni, int cnt, int per, int no) {
		tno = no;
		tname = name;
		setBackground(new Color(255, 255, 255));
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setSize(235, 135);
		setLayout(null);
		
		jl = new JLabel(img);
		jl.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl.setBounds(12, 10, 68, 74);
		add(jl);
		
		jl_1 = new JLabel("이름: "+name);
		jl_1.setBounds(105, 10, 118, 21);
		add(jl_1);
		
		jl_2 = new JLabel("학력: "+uni);
		jl_2.setBounds(105, 48, 118, 21);
		add(jl_2);
		
		jl_3 = new JLabel(BF.getIcon("icon/pencil.png", 30, 30));
		jl_3.setBounds(12, 94, 43, 31);
		add(jl_3);
		
		jl_4 = new JLabel("총 문제풀이한 개수: "+cnt+"개");
		jl_4.setBounds(67, 94, 156, 15);
		add(jl_4);
		
		jl_5 = new JLabel("답변률: "+per+"%");
		jl_5.setForeground(Color.red);
		jl_5.setBounds(67, 110, 156, 15);
		add(jl_5);
	}

}
