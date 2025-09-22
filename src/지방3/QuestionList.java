package 지방3;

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
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class QuestionList extends BF {

	private JPanel contentPane;
	JLabel jl;
	JLabel jl_1;
	JComboBox comboBox;
	JComboBox comboBox_1;
	JLabel jl_2;
	JScrollPane jsp;
	JPanel jp;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QuestionList frame = new QuestionList();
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
	public QuestionList() {
		setTitle("\uC9C8\uBB38 \uBAA9\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 556, 495);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uC9C8\uBB38 \uBAA9\uB85D");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 540, 55);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uC815\uB82C:");
		jl_1.setBounds(36, 65, 38, 33);
		contentPane.add(jl_1);
		
		comboBox = new JComboBox();
		comboBox.addActionListener(new ComboBoxActionListener());
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4", "\uCD5C\uADFC \uB4F1\uB85D\uC21C", "\uBB38\uC81C\uBC88\uD638\uC21C", "\uD68C\uC6D0\uBC88\uD638\uC21C"}));
		comboBox.setBounds(86, 65, 136, 33);
		contentPane.add(comboBox);
		
		comboBox_1 = new JComboBox();
		comboBox_1.addActionListener(new ComboBox_1ActionListener());
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4"}));
		comboBox_1.setBounds(292, 65, 136, 33);
		contentPane.add(comboBox_1);
		
		jl_2 = new JLabel("\uD559\uB144:");
		jl_2.setBounds(242, 65, 38, 33);
		contentPane.add(jl_2);
		
		jsp = new JScrollPane();
		jsp.setBorder(null);
		jsp.setBounds(22, 109, 487, 337);
		contentPane.add(jsp);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jsp.setViewportView(jp);
		jp.setLayout(null);
		addLogo();
		setitem();
		load();
	}
	private void setitem() {
		try {
			var rs = res("select * from catalog c join user u using(uno) where tno = "+uno+" group by grade order by grade desc");
			while(rs.next()) {
				comboBox_1.addItem(rs.getString("grade"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	String where = "", order = "";

	private void load() {
		jp.removeAll();
		try {
			var rs = res("select * from catalog c join user u using(uno) where tno = 1 "+where+ order);
			int i = 0;
			while(rs.next()) {
				PanelQuestionList215230 pp = new PanelQuestionList215230(getIcon("question/"+rs.getInt("type")+".jpg", 168, 94), rs.getString("name")+" ("+rs.getString("grade")+")", rs.getString("title"));
				pp.setLocation(10+225*(i%2), 10+240*(i/2));
				String s = rs.getString("explan");
				int cno = rs.getInt("cno");
				pp.jb.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						if(s==null) {
							var t = new SolvedQuestion(cno);
							t.addWindowListener(new WindowAdapter() {
								public void windowClosed(java.awt.event.WindowEvent e) {
									load();
								};
							});
							showPage(t);
						}
						else {
							msgErr("이미 풀어준 문제입니다.");
						}
					}
				});
				jp.add(pp);
				i++;
			}
			jp.setPreferredSize(new Dimension(jsp.getWidth()-25, 10+240*(i/2+(i%2==0?0:1))));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		jp.repaint();
		jp.revalidate();
	}
	private class ComboBoxActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(comboBox.getSelectedIndex()==0)
				order = "";
			else if(comboBox.getSelectedIndex()==1)
				order = " order by date desc";
			else if(comboBox.getSelectedIndex()==2)
				order = " order by type";
			else
				order = " order by uno";
			load();
		}
	}
	private class ComboBox_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(comboBox_1.getSelectedIndex()==0)
				where = "";
			else
				where = " and grade = '"+comboBox_1.getSelectedItem()+"'";
			load();
		}
	}
}
