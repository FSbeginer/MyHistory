package Áö¹æ3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.sql.SQLException;
import java.util.ArrayList;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TeacherList extends BF {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TeacherList frame = new TeacherList();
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
	int no;
	String name;
	JLabel jl;
	JPanel jp;
	public TeacherList() {
		setTitle("\uC120\uC0DD\uB2D8 \uBAA9\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 582, 320);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uC120\uC0DD\uB2D8\uC744 \uC120\uD0DD\uD558\uC138\uC694!");
		jl.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 566, 39);
		contentPane.add(jl);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 63, 542, 156);
		contentPane.add(jp);
		jp.setLayout(null);
		
		comboBox = new JComboBox();
		comboBox.addActionListener(new ComboBoxActionListener());
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4", "\uB2F5\uBCC0\uB960\uC21C", "\uBB38\uC81C\uD480\uC774\uAC00 \uB9CE\uC740 \uC21C"}));
		comboBox.setBounds(426, 10, 128, 29);
		contentPane.add(comboBox);
		
		addLogo();
		load();
	}
	ArrayList<PanelTeacherList235135> plist = new ArrayList<>();
	private void load() {
		jp.removeAll();
		plist.clear();
		try (var rs = res("select *, count(explan) / count(*) *100 per, count(explan) cnt   from teacher t join catalog c using(tno) group by tno "+order)) {
			int  i = 0;
			while(rs.next()) {
				PanelTeacherList235135 pp =new PanelTeacherList235135(getIcon("teacher/"+rs.getInt("tno")+".jpg", 75, 75), rs.getString("name"), rs.getString("uni"), rs.getInt("cnt"), rs.getInt("per"), rs.getInt("tno"));
				pp.jl.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if(e.getClickCount()==2) {
							no = pp.tno;
							name = pp.tname;
							dispose();
						}
					}
				});
				pp.jl.addMouseListener(new JpMouseListener());
				pp.jl.addMouseMotionListener(new JpMouseMotionListener());
				pp.addMouseListener(new JpMouseListener());
				pp.addMouseMotionListener(new JpMouseMotionListener());
				pp.setLocation(10+245*i, 0);
				jp.add(pp);
				plist.add(pp);
				i++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		jp.repaint();
		jp.revalidate();
	}

	int cx;
	JComboBox comboBox;
	private class JpMouseListener extends MouseAdapter {
		@Override
		public void mousePressed(MouseEvent e) {
			cx = e.getX();
		}
	}
	private class JpMouseMotionListener extends MouseMotionAdapter {
		@Override
		public void mouseDragged(MouseEvent e) {
			int dir = e.getX()-cx;
			if(outOfRange(dir)) return;
			for (var pp : plist) {
				pp.setLocation(pp.getX()+dir, 0);
			}
		}

		private boolean outOfRange(int dir) {
			return (plist.get(0).getX()>0 && dir >0)||(plist.get(plist.size()-1).getX()<jp.getWidth()-plist.get(0).getWidth()&&dir <0);
		}
	}
	String order = "";
	private class ComboBoxActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(comboBox.getSelectedIndex()==0)
				order = "";
			else if (comboBox.getSelectedIndex()==1)
				order = " order by per desc";
			else
				order = " order by cnt desc";
			load();
		}
	}
}
