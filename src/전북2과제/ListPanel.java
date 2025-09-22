package ÀüºÏ2°úÁ¦;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ListPanel extends JPanel {
	private JLabel jl;
	private JPanel jp;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JButton jb;
	private JButton jb_1;
	int pno;
	int uno;
	
	/**
	 * Create the panel.
	 */
	public ListPanel(String name, String nick, String type, long tar, long vat, int uno, int pno) {
		this.pno = pno;
		this.uno = uno;
		
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setLayout(null);

		jl = new JLabel(new ImageIcon(Toolkit.getDefaultToolkit().getImage("./datafiles/È¸¿ø/" + uno + ".jpg").getScaledInstance(80, 66, 4)));
		jl.setBounds(12, 10, 80, 66);
		add(jl);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(104, 10, 149, 74);
		add(jp);
		jp.setLayout(new GridLayout(0, 1, 0, 0));

		jl_1 = new JLabel("ÀÌ¸§ : " + name);
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jp.add(jl_1);

		jl_2 = new JLabel("´Ð³×ÀÓ: " + nick);
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jp.add(jl_2);

		jl_3 = new JLabel("¹°Ç°Á¾·ù: " + type);
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jp.add(jl_3);

		jl_4 = new JLabel("°ü¼¼: " + tar);
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jp.add(jl_4);

		jl_5 = new JLabel("ºÎ°¡¼¼: " + vat);
		jl_5.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jp.add(jl_5);

		jb = new JButton("\uB0A9\uBD80 \uB3C5\uCD09");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(133, 86, 97, 23);
		add(jb);

		if (vat == 0 && tar == 0) {
			jb_1 = new JButton("\uACC4\uC0B0\uD558\uAE30");
			jb_1.addActionListener(new Jb_1ActionListener());
			jb_1.setBounds(12, 86, 97, 23);
			add(jb_1);
		}
		
		BaseFrame.setButton(this);
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			BaseFrame.Show(new Calculate(pno, uno));
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			AdminMain.dunning(BaseFrame.no, pno, uno);
		}
	}
}
