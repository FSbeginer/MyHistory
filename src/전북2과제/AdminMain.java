package ÀüºÏ2°úÁ¦;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.FontUIResource;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Panel;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AdminMain extends BaseFrame {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JPanel jp;
	private JLabel jl_5;
	private JLabel jl_6;
	
///
	ArrayList<Integer> pno = new ArrayList<>();
	int index = 3;
///
	

	public AdminMain() {
		FontUI.SetDefaultFont(new FontUIResource("¸¼Àº °íµñ", Font.BOLD, 13));
		setTitle("\uAD00\uB9AC\uC790");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 739, 468);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("");
		jl.setBorder(new MatteBorder(1, 0, 0, 1, (Color) new Color(0, 0, 0)));
		jl.setBounds(0, 59, 723, 15);
		contentPane.add(jl);
		
		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 40 , 40));
		jl_1.setBounds(227, 20, 48, 35);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("ADMIN MAIN");
		jl_2.addMouseListener(new Jl_2MouseListener());
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 16));
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jl_2.setBounds(281, 20, 117, 35);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("19\uAC1C \uB0A8\uC558\uB2F5\uB2C8\uB2E4.");
		jl_3.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_3.setForeground(new Color(255, 0, 0));
		jl_3.setBounds(565, 404, 117, 15);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uC804\uCCB4\uB85C \uBCF4\uAE30->");
		jl_4.addMouseListener(new Jl_4MouseListener());
		jl_4.setBounds(610, 69, 84, 22);
		contentPane.add(jl_4);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(25, 101, 657, 293);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(0, 3, 30, 0));
		
		jl_5 = new JLabel("<");
		jl_5.setHorizontalAlignment(SwingConstants.CENTER);
		jl_5.addMouseListener(new Jl_5MouseListener());
		jl_5.setBounds(0, 198, 24, 35);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel(">");
		jl_6.setHorizontalAlignment(SwingConstants.CENTER);
		jl_6.addMouseListener(new Jl_6MouseListener());
		jl_6.setBounds(687, 208, 24, 35);
		contentPane.add(jl_6);
		
		dataSet();
		addPanel(-1);
		Show();
	}
	
	private void addPanel(int dir) {
		index = index+dir*3;
		
		jp.removeAll();
		try {
			for (int cnt = 0;  cnt < 3; cnt++) {
				jp.add(new AdminPanel(pno.get(index+cnt)));
			}
		} catch (Exception e) {
		}
		jp.revalidate();
		jp.repaint();

		if(index==0) jl_5.setEnabled(false);
		else jl_5.setEnabled(true);
		
		if(index==((pno.size()-1)/3)*3) jl_6.setEnabled(false);
		else jl_6.setEnabled(true);
	}

	
	
	private void dataSet() {
		try {
			var rs = Connect.stmt.executeQuery("select p.* from notpay n, purchase p where n.pno = p.pno and whether = 0 and p.ano = '"+no+"' order by p.price");
			while (rs.next()) {
				pno.add(rs.getInt("pno"));
			}
			jl_3.setText(pno.size()+"°³ ³²¾Ò½À´Ï´Ù.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private class Jl_5MouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			if(jl_5.isEnabled())
				addPanel(-1);
		}
	}
	private class Jl_6MouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			if(jl_6.isEnabled())
				addPanel(1);
		}
	}
	private class Jl_2MouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			msgInfo("·Î±×¾Æ¿ô µÇ¾ú½À´Ï´Ù.");
			AdminMain.this.dispose();
		}
	}
	private class Jl_4MouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			Show(new MyUserList());
		}
	}
	public static void dunning(int ano, int pno, int uno) {
		try {
			Connect.stmt.execute("insert into dunning values(null, '"+pno+"', '"+uno+"', '"+ano+"')");
			msgInfo("µ¶ÃË¿Ï·á.");
		} catch (Exception e) {
		}
	}
}
