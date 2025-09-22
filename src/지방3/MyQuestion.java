package 지방3;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.Icon;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class MyQuestion extends BF {

	private JPanel contentPane;
	JLabel jl;
	JScrollPane jsp;
	JTable jt;
	JComboBox comboBox;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MyQuestion frame = new MyQuestion(0);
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
	public MyQuestion(int idx) {
		setTitle("\uB0B4 \uC9C8\uBB38");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 616, 408);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uB0B4 \uC9C8\uBB38");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 600, 60);
		contentPane.add(jl);
		
		jsp = new JScrollPane();
		jsp.setBounds(12, 94, 576, 265);
		contentPane.add(jsp);
		
		jt = new JTable() {
			@Override
			public Class<?> getColumnClass(int column) {
				if(column==5)
					return Icon.class;
				return super.getColumnClass(column);
			}
		};
		jt.addMouseListener(new JtMouseListener());
		jsp.setViewportView(jt);
		
		comboBox = new JComboBox();
		comboBox.addActionListener(new ComboBoxActionListener());
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"\uC804\uCCB4", "\uB2F5\uBCC0\uC644\uB8CC", "\uB2F5\uBCC0  \uBBF8\uC644\uB8CC"}));
		comboBox.setBounds(441, 55, 147, 29);
		contentPane.add(comboBox);
		
		setmodel();
		comboBox.setSelectedIndex(idx);
		addLogo();
	}

	DefaultTableModel model;
	private void setmodel() {
		model = new DefaultTableModel("번호,선생님,타이틀,질문,답변,문제이미지".split(","),0);
		jt.setModel(model);
		jt.setRowHeight(100);
		jt.getColumnModel().getColumn(0).setMaxWidth(50);
		jt.getColumnModel().getColumn(1).setMaxWidth(65);
		jt.getColumnModel().getColumn(5).setMinWidth(200);
		var render = new DefaultTableCellRenderer() {{setHorizontalAlignment(SwingConstants.CENTER);}};
		var render2 = new DefaultTableCellRenderer() {{setVerticalAlignment(SwingConstants.TOP);}};
		for (int i = 0; i < jt.getColumnCount()-1; i++) {
			if(i<2)
				jt.getColumnModel().getColumn(i).setCellRenderer(render);
			else
				jt.getColumnModel().getColumn(i).setCellRenderer(render2);
		}
		menu = new JPopupMenu();
		JMenuItem item = new JMenuItem("변경");
		item.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(jt.getValueAt(jt.getSelectedRow(), 4).equals("<html>")) {
					var t = new TeacherList();
					t.addWindowListener(new WindowAdapter() {
						@Override
						public void windowClosed(WindowEvent e) {
							if(t.name!=null) {
								try {
									execute("update catalog set tno = "+t.no+" where cno="+cnos.get(jt.getSelectedRow()));
								} catch (SQLException e1) {
								}
								load();
							}
						}
					});
					showPage(t);
				}
				else {
					msgErr("답변이 있는 경우는 선생님을 변경할 수 없습니다.");
				}
			}
		});
		menu.add(item);
	}
	JPopupMenu menu;
	String where = "";
	ArrayList<Integer> cnos = new ArrayList<>();
	private void load() {
		model.setRowCount(0);
		cnos.clear();
		try (var rs = res("select * from catalog c join teacher t using(tno) join user u using(uno)  where uno = "+uno+where)) {
			while(rs.next()) {
				cnos.add(rs.getInt("cno"));
				model.addRow(new Object[] {model.getRowCount()+1, rs.getString("name"), "<html>"+rs.getString("title"), "<html>"+rs.getString("questionexplan"), "<html>"+(rs.getString("explan")==null ? "": rs.getString("explan")), getIcon("question/"+rs.getInt("type")+".jpg", 200, 100)});
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private class JtMouseListener extends MouseAdapter {
		@Override
		public void mouseClicked(MouseEvent e) {
			if(SwingUtilities.isRightMouseButton(e)) {
				jt.changeSelection(jt.getSelectedRow(), 0, false, false);
				menu.show(jt, e.getX(), e.getY());
			}
		}
	}
	private class ComboBoxActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(comboBox.getSelectedIndex()==0)
				where = "";
			else if(comboBox.getSelectedIndex()==1)
				where = " and explan is not null";
			else
				where = " and explan is null";
			load();
		}
	}
}
