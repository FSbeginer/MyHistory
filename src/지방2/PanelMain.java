package 지방2;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.border.LineBorder;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.sql.Date;

import javax.swing.SwingConstants;

public class PanelMain extends JPanel {
	JLabel jl;
	JPanel jp;
	JLabel jl_1;
	JLabel jl_2;

	/**
	 * Create the panel.
	 */
	public PanelMain(ImageIcon img, String name, int price, Date s, Date e, int sale) {
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		jl = new JLabel(img);
		add(jl, BorderLayout.CENTER);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		add(jp, BorderLayout.SOUTH);
		jp.setLayout(new GridLayout(0, 1, 0, 0));
		
		if(name.length()>10)
			name = name.substring(0,10)+"...";
		jl_1 = new JLabel(name);
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_1);
		
		jl_2 = new JLabel(price+"원");
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(jl_2);
		if(BF.isSale(s, e))
			jl_2.setText("<html><strike>"+price+"원</strike> <font color = red>"+(price - BF.getDiscount(price, sale))+"원");
	}

}
