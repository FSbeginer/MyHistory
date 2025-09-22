package Test;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.MatteBorder;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.FlowLayout;
import javax.swing.ScrollPaneConstants;

public class MyUserList extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JComboBox jcb;
	private JLabel jl_2;
	private JComboBox jcb_1;
	private JScrollPane jsp;
	private JPanel jp;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MyUserList frame = new MyUserList();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MyUserList() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 677, 450);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("My \uD68C\uC6D0 \uB9AC\uC2A4\uD2B8");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 18));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 661, 68);
		contentPane.add(jl);

		jl_1 = new JLabel("\uB098\uC758 \uD68C\uC6D0:");
		jl_1.setBounds(38, 73, 90, 30);
		contentPane.add(jl_1);

		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4" }));
		jcb.setBounds(128, 77, 109, 23);
		contentPane.add(jcb);

		jl_2 = new JLabel("\uD488\uBAA9\uBCC4");
		jl_2.setBounds(261, 73, 90, 30);
		contentPane.add(jl_2);

		jcb_1 = new JComboBox();
		jcb_1.addActionListener(new Jcb_1ActionListener());
		jcb_1.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4" }));
		jcb_1.setBounds(352, 78, 109, 23);
		contentPane.add(jcb_1);

		jsp = new JScrollPane();
		jsp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		jsp.setBackground(new Color(255, 255, 255));
		jsp.setBounds(38, 121, 594, 262);
		contentPane.add(jsp);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(null);

		load("");
		addItems();
	}
	ArrayList<Integer> unos = new ArrayList<>();	
	
	private void addItems() {
		try (var rs = Connect.res("select uno, name from purchase p join notpay n using(pno) join user u using(uno) where ano = "+BF.uno+" and whether = 0"+" group by uno order by uno asc")) {
			while(rs.next()) {
				unos.add(rs.getInt("uno"));
				System.out.println(rs.getInt("uno"));
				jcb.addItem(rs.getString("name"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		try (var rs = Connect.res("select * from type t")) {
			while(rs.next())
				jcb_1.addItem(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void load(String s) {
		jp.removeAll();
		try (var rs = Connect.res("select * from purchase p join notpay n using(pno) where ano = " + BF.uno
				+ " and whether = 0 "+s+" order by price desc")) {
			int i = 0;
			while (rs.next()) {
				var up = new UserPanel(rs.getInt("pno"));
				up.setLocation(0+(290*(i%2)), 0+(160*(i/2)));
				jp.add(up);
				i++;
			}
			jp.setPreferredSize(new Dimension(600, 200*(i/2)+1));
			System.out.println(jp.getSize());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		jp.repaint();
		jp.revalidate();
		
	}

	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			int a = jcb.getSelectedIndex(), b = jcb_1.getSelectedIndex();
			if(a== 0&&b==0)
				load("");
			else if(b==0)
				load(" and uno = "+unos.get(a-1));
			else 
				load(" and uno = "+unos.get(a-1)+" and tno = "+b);
		}
	}
	private class Jcb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			int a = jcb.getSelectedIndex(), b = jcb_1.getSelectedIndex();
			if(a==0&&b==0)
				load("");
			else if(a==0)
				load(" and tno = "+b);
			else
				load(" and uno = "+unos.get(a-1)+" and tno = "+b);
		}
	}
}
