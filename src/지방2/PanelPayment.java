package Áö¹æ2;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Dimension;

public class PanelPayment extends JPanel {
	JPanel jp;
	JCheckBox checkBox;
	JLabel jl;
	JPanel jp_1;
	JLabel jl_1;
	JLabel jl_2;

	/**
	 * Create the panel.
	 */
	String size;
	int price, discount, sno, pno;
	public PanelPayment(ImageIcon img, String name, int price, int discount, int sno, String size, int pno) {
		this.pno = pno;
		this.price = price;
		this.sno = sno;
		this.discount = discount;
		this.size = size;
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		jp = new JPanel();
		jp.setPreferredSize(new Dimension(160, 160));
		jp.setBackground(new Color(255, 255, 255));
		add(jp, BorderLayout.WEST);
		jp.setLayout(new GridLayout(1, 0, 0, 0));
		
		checkBox = new JCheckBox("");
		checkBox.setPreferredSize(new Dimension(80, 80));
		checkBox.setBackground(new Color(255, 255, 255));
		checkBox.setHorizontalAlignment(SwingConstants.CENTER);
		jp.add(checkBox);
		
		jl = new JLabel(img);
		jl.setPreferredSize(new Dimension(80, 80));
		jp.add(jl);
		
		jp_1 = new JPanel();
		jp_1.setBackground(new Color(255, 255, 255));
		add(jp_1, BorderLayout.CENTER);
		jp_1.setLayout(new GridLayout(0, 1, 0, 0));
		
		jl_1 = new JLabel("   "+name);
		jp_1.add(jl_1);
		
		jl_2 = new JLabel("   "+String.format("%,d", price));
		jp_1.add(jl_2);
	}

}
