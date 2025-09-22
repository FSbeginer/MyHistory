package 지방3;

import java.awt.EventQueue;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class RankingInfo extends JDialog {

	private JPanel contentPane;
	JScrollPane jsp;
	JTable jt;
	JButton jb;

	/**
	 * Launch the application.
	 */


	/**
	 * Create the frame.
	 */
	public RankingInfo(JFrame prev, Object[] infos) {
		super(prev, "정보", true);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 402);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jsp = new JScrollPane();
		jsp.setBounds(0, 0, 434, 270);
		contentPane.add(jsp);
		
		jt = new JTable();
		jsp.setViewportView(jt);
		
		jb = new JButton("\uD504\uB9B0\uD2B8\uD558\uAE30");
		jb.setFont(new Font("굴림", Font.PLAIN, 20));
		jb.addActionListener(new JbActionListener());
		jb.setBounds(80, 307, 257, 46);
		contentPane.add(jb);
		
		BF.setGreen(jb);
		DefaultTableModel model = new DefaultTableModel("이름,학년,점수".split(","),0) {{addRow(infos);}};
		var render = new DefaultTableCellRenderer() {{setHorizontalAlignment(SwingConstants.CENTER);}};
		jt.setModel(model);
		jt.setDefaultRenderer(Object.class, render);
		setLocationRelativeTo(null);
		setVisible(true);
		
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			try {
				jt.print();
			} catch (PrinterException e1) {
				e1.printStackTrace();
			}
		}
	}
}
