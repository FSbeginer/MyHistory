package 지방3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Point;

import javax.swing.border.MatteBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.MouseMotionAdapter;
import java.sql.SQLException;
import java.awt.event.MouseEvent;

public class Note extends BF {

	private JPanel contentPane;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JTextField jtf;
	JLabel jl_3;
	JComboBox comboBox;
	JPanel jp;
	JButton jb;
	JButton jb_1;
	JButton jb_2;
	JLabel jl_4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Note frame = new Note();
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
	public Note() {
		setTitle("\uC624\uB2F5\uB178\uD2B8");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 588, 478);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl_3 = new JLabel(" \uC815\uB2F5:");
		jl_3.setBounds(304, 106, 57, 15);
		contentPane.add(jl_3);
		
		jl = new JLabel("\uC624\uB2F5\uB178\uD2B8");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 572, 55);
		contentPane.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setBounds(10, 65, 380, 23);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("");
		jl_2.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_2.setHorizontalAlignment(SwingConstants.CENTER);
		jl_2.setBounds(12, 105, 247, 86);
		contentPane.add(jl_2);
		
		jtf = new JTextField();
		jtf.setOpaque(false);
		jtf.setBounds(304, 105, 256, 86);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		comboBox = new JComboBox();
		comboBox.setBounds(416, 201, 144, 31);
		contentPane.add(comboBox);
		
		jp = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				for (var p : points) {
					g.fillOval(p.x-4, p.y-4, 8, 8);
				}
			}
		};
		jp.addMouseMotionListener(new JpMouseMotionListener());
		jp.setBorder(new LineBorder(new Color(0, 0, 0)));
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(10, 242, 550, 149);
		contentPane.add(jp);
		
		jb = new JButton("<");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(12, 406, 97, 23);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uD655\uC778\uD558\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(219, 406, 138, 23);
		contentPane.add(jb_1);
		
		jb_2 = new JButton(">");
		jb_2.addActionListener(new Jb_2ActionListener());
		jb_2.setBounds(463, 406, 97, 23);
		contentPane.add(jb_2);
		
		jl_4 = new JLabel("\uC624\uB2F5\uC774 \uC5C6\uC2B5\uB2C8\uB2E4.");
		jl_4.setVisible(false);
		jl_4.setFont(new Font("굴림", Font.BOLD, 20));
		jl_4.setForeground(new Color(255, 0, 0));
		jl_4.setHorizontalAlignment(SwingConstants.CENTER);
		jl_4.setBounds(0, 56, 572, 383);
		contentPane.add(jl_4);
		
		comboBox.setRenderer(new myRender());
		JLabel ss = new JLabel(getIcon("icon/pencil.png", 20, 20)) {{setText("그리기");}};
		JLabel sss = new JLabel(getIcon("icon/eraser.png", 20, 20)) {{setText("지우기");}};
		comboBox.addItem(ss);
		comboBox.addItem(sss);
		comboBox.setBackground(Color.white);
		comboBox.setSelectedIndex(1);
		comboBox.addActionListener(new ComboBoxActionListener());
		setGreen(jb, jb_1, jb_2);
		load();
	}
	int idx = 0, max = 0, wno;
	double ans;
	private void load() {
		try {
			var rs = res("select *, count(*) over() max from wrong where uno = "+uno+" limit "+idx+", 1");
			if(rs.next()) {
				max = rs.getInt("max");
				ans = rs.getDouble("ans");
				wno = rs.getInt("wno");
				jl_2.setText(rs.getString("que"));
			}
			else {
				for (var comp : contentPane.getComponents()) {
					comp.setVisible(false);
				}
				jl.setVisible(true);
				jl_4.setVisible(true);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		jl_1.setText("<html>풀어야 할 문제가 <font color = red>"+max+"개</font> 남았습니다.");
		jb.setEnabled(idx!=0);
		jb_2.setEnabled(idx!=max-1);
	}
	
	class myRender extends JLabel implements ListCellRenderer{
		@Override
		public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected,
				boolean cellHasFocus) {
			JLabel jl = (JLabel) value;
			setText(jl.getText());
			setIcon(jl.getIcon());
			return this;
		}
	}
	 
	ArrayList<Point> points = new ArrayList<>();
	private class ComboBoxActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(comboBox.getSelectedIndex()==0) {
				msgInfo("그리기를 실행하겠습니다.");
			}
			else {
				points.clear();
				jp.repaint();
			}
		}
	}
	private class JpMouseMotionListener extends MouseMotionAdapter {
		@Override
		public void mouseDragged(MouseEvent e) {
			if(comboBox.getSelectedIndex()==0) {
				points.add(e.getPoint());
				jp.repaint();
			}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var txt = jtf.getText();
			if(txt.isBlank()) {
				msgErr("답을 입력해주세요.");
				return;
			}
			
			try {
				double input = Double.parseDouble(txt);
				if(input==ans) {
					msgInfo("정답입니다.");
					reset();
					execute("delete from wrong where wno = "+wno);
					idx=0;
					load();
					if(jl_4.isVisible()) {
						msgInfo("모든 문제를 풀었습니다.");
						dispose();
					}
				}
				else {
					msgErr("틀린 답입니다.");
					reset();
				}
			} catch (NumberFormatException | SQLException e1) {
				msgErr("틀린 답입니다.");
				reset();
			}
		}

		private void reset() {
			jtf.setText("");
			points.clear();
			jp.repaint();
		}
	}
	private class Jb_2ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			idx++;
			load();
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			idx--;
			load();
		}
	}
}
