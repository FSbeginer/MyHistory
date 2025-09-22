package 전북2과제;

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
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.awt.event.ItemListener;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.awt.event.ItemEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MyUserList extends BaseFrame {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JComboBox jcb;
	private JComboBox jcb_1;
	private JLabel jl_3;
	private JScrollPane jsp;
	private JPanel jp;
	boolean stop = false;

	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public MyUserList() {
		setTitle("My \uD68C\uC6D0 \uB9AC\uC2A4\uD2B8");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 634, 456);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("My \uD68C\uC6D0 \uB9AC\uC2A4\uD2B8");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 18));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(230, 10, 168, 39);
		contentPane.add(jl);

		jl_1 = new JLabel("");
		jl_1.setBorder(new MatteBorder(1, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl_1.setBounds(0, 54, 618, 9);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uB098\uC758 \uD68C\uC6D0:");
		jl_2.setBounds(65, 64, 65, 15);
		contentPane.add(jl_2);

		jcb = new JComboBox();
		jcb.addActionListener(new JcbActionListener());
		jcb.setModel(new DefaultComboBoxModel(new String[] { "\uC804\uCCB4" }));
		jcb.setBounds(142, 59, 106, 30);
		contentPane.add(jcb);

		jcb_1 = new JComboBox();
		jcb_1.addActionListener(new Jcb_1ActionListener());
		jcb_1.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4"}));
		jcb_1.setBounds(340, 59, 106, 30);
		contentPane.add(jcb_1);

		jl_3 = new JLabel("\uD488\uBAA9\uBCC4:");
		jl_3.setBounds(274, 64, 57, 15);
		contentPane.add(jl_3);

		jsp = new JScrollPane();
		jsp.setBounds(12, 89, 594, 287);
		contentPane.add(jsp);

		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));

		addItems();
		dataSet(false, false);
		Show();
	}

	private void addItems() {
		try {
			List<String> list = new ArrayList<String>();
			
			try (var pre = Connect.Prepared("select u.name from purchase p join user u using(uno) join admin a using(ano) join notpay n using(pno) where n.whether = 0 and ano = "+ no + " order by uno")) {
				var rs = pre.executeQuery();
				while (rs.next()) {
					var name = rs.getString(1);
					if (!list.contains(name)) {
						jcb.addItem(name);
						list.add(name);
					}
				}
			}

			try (var pre= Connect.Prepared("select * from type")) {
				var rs2 = pre.executeQuery();
				while (rs2.next()) {
					jcb_1.addItem(rs2.getString("name"));
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void dataSet(boolean findUser, boolean findType) {
		jp.removeAll();
		try {
			String sql = "select p.*, u.name, i.nick ,t.name as tname, t.percent from user u join purchase p using(uno) join type t using(tno) join notpay n using(pno) join information i using(uno) where n.whether = 0 and p.ano = '"
					+ no + "'" + (findUser ? " and u.name = '" + jcb.getSelectedItem() + "'" : "")
					+ (findType ? " and t.name = '" + jcb_1.getSelectedItem() + "'" : "");
			var rs = Connect.stmt.executeQuery(sql);
			int i = 0;
			while (rs.next()) {
				i++;
				var panel = new ListPanel(rs.getString("name"), rs.getString("nick"), rs.getString("tname"),
						rs.getLong("tar"), rs.getLong("vat"), rs.getInt("uno"), rs.getInt("pno"));
				panel.setPreferredSize(new Dimension(265, 122));
				jp.add(panel);
			}
			i = i / 2 + i % 2;
			if(i == 0) {
				repaint();
				msgErr("검색결과가 없습니다.");
				stop = true;
				jcb.setSelectedIndex(0);
				jcb_1.setSelectedIndex(0);
				dataSet(false, false);
				stop = false;
				return;
			}
				
//			jp.setLayout(new GridLayout(i, 10, 10));
			jp.setPreferredSize(new Dimension((265) * 2, (137) * i));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		jp.repaint();
		jp.revalidate();
	}


	private class JcbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(stop)
				return;
			if (jcb.getSelectedIndex() == 0 && jcb_1.getSelectedIndex() == 0)
				dataSet(false, false);
			else if (jcb.getSelectedIndex() != 0 && jcb_1.getSelectedIndex() == 0)
				dataSet(true, false);
			else
				dataSet(true, true);
		}
	}
	private class Jcb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(stop)
				return;
			if (jcb.getSelectedIndex() == 0 && jcb_1.getSelectedIndex() == 0)
				dataSet(false, false);
			else if (jcb.getSelectedIndex() == 0 && jcb_1.getSelectedIndex() != 0)
				dataSet(false, true);
			else
				dataSet(true, true);
		}
	}
}
