package 지방3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.sql.SQLException;

import javax.swing.border.MatteBorder;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class 통계 extends BF {

	private JPanel contentPane;
	JLabel jl;
	JPanel jp;
	JComboBox comboBox;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JLabel jl_5;
	JLabel jl_6;
	JLabel jl_7;
	JLabel jl_8;
	JLabel jl_9;
	JLabel jl_10;
	JLabel jl_11;
	JLabel jl_12;
	JLabel jl_13;
	JLabel jl_14;
	JLabel jl_15;
	JLabel jl_16;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					통계 frame = new 통계();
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
	public 통계() {
		setTitle("\uD1B5\uACC4");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 633, 451);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uD1B5\uACC4");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 617, 58);
		contentPane.add(jl);
		
		jp = new JPanel();
		jp.setBorder(new MatteBorder(0, 1, 1, 0, (Color) new Color(0, 0, 0)));
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(58, 68, 536, 283);
		contentPane.add(jp);
		jp.setLayout(null);
		
		comboBox = new JComboBox();
		comboBox.addActionListener(new ComboBoxActionListener());
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"\uC778\uAE30\uB9CE\uC740 \uC120\uC0DD\uB2D8", "\uC5B4\uB824\uC6B4 \uBB38\uC81C"}));
		comboBox.setBounds(376, 10, 148, 36);
		jp.add(comboBox);
		
		jl_6 = new JLabel("");
		jl_6.setOpaque(true);
		jl_6.setHorizontalAlignment(SwingConstants.CENTER);
		jl_6.setBounds(41, 268, 57, 15);
		jp.add(jl_6);
		
		jl_7 = new JLabel("");
		jl_7.setOpaque(true);
		jl_7.setHorizontalAlignment(SwingConstants.CENTER);
		jl_7.setBounds(140, 268, 57, 15);
		jp.add(jl_7);
		
		jl_8 = new JLabel("");
		jl_8.setOpaque(true);
		jl_8.setHorizontalAlignment(SwingConstants.CENTER);
		jl_8.setBounds(246, 268, 57, 15);
		jp.add(jl_8);
		
		jl_9 = new JLabel("");
		jl_9.setOpaque(true);
		jl_9.setHorizontalAlignment(SwingConstants.CENTER);
		jl_9.setBounds(350, 268, 57, 15);
		jp.add(jl_9);
		
		jl_10 = new JLabel("");
		jl_10.setOpaque(true);
		jl_10.setHorizontalAlignment(SwingConstants.CENTER);
		jl_10.setBounds(451, 268, 57, 15);
		jp.add(jl_10);
		
		jl_1 = new JLabel("20%");
		jl_1.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_1.setBounds(0, 288, 57, 15);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("40%");
		jl_2.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_2.setBounds(0, 229, 57, 15);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("60%");
		jl_3.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_3.setBounds(0, 169, 57, 15);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("80%");
		jl_4.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_4.setBounds(0, 115, 57, 15);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("100%");
		jl_5.setHorizontalAlignment(SwingConstants.RIGHT);
		jl_5.setBounds(0, 62, 57, 15);
		contentPane.add(jl_5);
		
		jl_11 = new JLabel("New label");
		jl_11.setHorizontalAlignment(SwingConstants.CENTER);
		jl_11.setBounds(99, 351, 57, 15);
		contentPane.add(jl_11);
		
		jl_12 = new JLabel("New label");
		jl_12.setHorizontalAlignment(SwingConstants.CENTER);
		jl_12.setBounds(198, 351, 57, 15);
		contentPane.add(jl_12);
		
		jl_13 = new JLabel("New label");
		jl_13.setHorizontalAlignment(SwingConstants.CENTER);
		jl_13.setBounds(303, 351, 57, 15);
		contentPane.add(jl_13);
		
		jl_14 = new JLabel("New label");
		jl_14.setHorizontalAlignment(SwingConstants.CENTER);
		jl_14.setBounds(408, 351, 57, 15);
		contentPane.add(jl_14);
		
		jl_15 = new JLabel("New label");
		jl_15.setHorizontalAlignment(SwingConstants.CENTER);
		jl_15.setBounds(509, 351, 57, 15);
		contentPane.add(jl_15);
		
		jl_16 = new JLabel("\uAC1C\uC218");
		jl_16.setBounds(12, 43, 57, 15);
		contentPane.add(jl_16);
		load();
	}
	private void load() {
		var jls = new JLabel[]{jl_6, jl_7, jl_8, jl_9, jl_10};
		var name = new JLabel[]{jl_11, jl_12, jl_13, jl_14, jl_15};
		Color[] c = {Color.red, Color.yellow, Color.green, Color.blue, Color.magenta};
		try (var rs = res("select *, count(*) cnt from catalog c join teacher t using(tno) group by "+group+" order by cnt desc, "+order+" limit 5;")) {
			int i = 0;
			int max = 0;
			while(rs.next()) {
				max =Math.max(max, rs.getInt("cnt"));
				jls[i].setBackground(c[i]);
				name[i].setText(rs.getString(group.equals("tno")?"name":"type"));
				if(comboBox.getSelectedIndex()==0) {
					jls[i].setToolTipText(rs.getString("cnt")+"/"+rs.getString("uni")+"/"+rs.getString("grade"));
				}else {
					jls[i].setToolTipText("<html><img src = 'file:datafiles/question/"+rs.getString("type")+".jpg' width = 300 height = 250>");
				}
				jls[i].setSize(jls[i].getWidth(), jp.getHeight()*rs.getInt("cnt")/max);
				jls[i].setLocation(jls[i].getX(), jp.getHeight()-jls[i].getHeight());
				i++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	String group = "tno", order = "name";

	private class ComboBoxActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(comboBox.getSelectedIndex()==0) {
				group = "tno";
				order = "name";
			}
			else {
				group = "type";
				order = "type";
			}
			load();
		}
	}
}
