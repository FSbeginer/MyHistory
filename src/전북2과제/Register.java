package 전북2과제;

import java.awt.EventQueue;
import java.awt.Font;
import java.sql.SQLException;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.FontUIResource;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Register extends BaseFrame {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel jl_6;
	private JLabel jl_7;
	private JComboBox jcb;
	private JTextField jtf;
	private JTextField jtf_1;
	private JTextField jtf_2;
	private JTextField jtf_3;
	private JTextField jtf_4;
	private JButton jb;
	private JButton jb_1;
	int ano;
	
	public Register() {
		FontUI.SetDefaultFont(new FontUIResource("맑은 고딕", Font.BOLD, 13));
		setTitle("\uBB3C\uD488\uB4F1\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 449);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("");
		jl.setBounds(0, 0, 49, 35);
		contentPane.add(jl);

		jl_1 = new JLabel("\uD574\uC678 \uC9C1\uAD6C \uBB3C\uD488\uB4F1\uB85D");
		jl_1.setBounds(51, 0, 223, 35);
		contentPane.add(jl_1);

		jl_2 = new JLabel("\uC885\uB958");
		jl_2.setBounds(40, 73, 92, 27);
		contentPane.add(jl_2);

		jl_3 = new JLabel("\uC0C1\uD488\uAC00\uACA9");
		jl_3.setBounds(40, 116, 92, 27);
		contentPane.add(jl_3);

		jl_4 = new JLabel("\uC218\uB7C9");
		jl_4.setBounds(40, 153, 92, 27);
		contentPane.add(jl_4);

		jl_5 = new JLabel("\uAD00\uB9AC\uC790 \uC120\uD0DD");
		jl_5.setBounds(40, 190, 92, 27);
		contentPane.add(jl_5);

		jl_6 = new JLabel("\uC911\uB7C9");
		jl_6.setBounds(40, 227, 92, 27);
		contentPane.add(jl_6);

		jl_7 = new JLabel("\uD569\uACC4");
		jl_7.setBounds(40, 264, 92, 27);
		contentPane.add(jl_7);

		jcb = new JComboBox();
		jcb.setBounds(144, 73, 178, 27);
		contentPane.add(jcb);

		jtf = new JTextField();
		jtf.setBounds(144, 116, 178, 27);
		contentPane.add(jtf);
		jtf.setColumns(10);

		jtf_1 = new JTextField();
		jtf_1.addKeyListener(new Jtf_1KeyListener());
		jtf_1.setColumns(10);
		jtf_1.setBounds(144, 153, 178, 27);
		contentPane.add(jtf_1);

		jtf_2 = new JTextField();
		jtf_2.setEditable(false);
		jtf_2.setColumns(10);
		jtf_2.setBounds(144, 190, 178, 27);
		contentPane.add(jtf_2);

		jtf_3 = new JTextField();
		jtf_3.setColumns(10);
		jtf_3.setBounds(144, 227, 178, 27);
		contentPane.add(jtf_3);

		jtf_4 = new JTextField();
		jtf_4.setEditable(false);
		jtf_4.setColumns(10);
		jtf_4.setBounds(144, 264, 178, 27);
		contentPane.add(jtf_4);

		jb = new JButton("\uBCC0\uACBD");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(334, 192, 97, 23);
		contentPane.add(jb);

		jb_1 = new JButton("\uB4F1\uB85D");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(35, 322, 333, 35);
		contentPane.add(jb_1);

		setButton(contentPane);
		set();
		Show();
	}

	private void set() {
		try {
			var rs = Connect.stmt.executeQuery("select * from type");
			while (rs.next()) {
				jcb.addItem(rs.getString("name") + "(" + rs.getString("percent") + ")");
			}
			adminChage();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	private void adminChage() {
		try {
			Random r = new Random();
			var rs2 = Connect.stmt.executeQuery("select name, ano from admin where ano = " + (r.nextInt(6) + 1));
			rs2.next();
			jtf_2.setText(rs2.getString(1));
			ano = rs2.getInt(2);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			adminChage();
		}
	}

	private class Jtf_1KeyListener extends KeyAdapter {
		@Override
		public void keyPressed(KeyEvent e) {
			if (e.getKeyCode() == KeyEvent.VK_ENTER) {
				if (IsEmptyField(jtf, jtf_1)) {
					return;
				}
				try {
					int price = Integer.parseInt(jtf.getText());
					int cnt = Integer.parseInt(jtf_1.getText());
					jtf_4.setText(price * cnt + "");
				} catch (Exception e2) {
					msgErr("숫자만 입력 가능합니다.");
					jtf.setText("");
					jtf_1.setText("");
				}
			} else {
				jtf_4.setText("");
			}
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if (IsEmptyField(jtf, jtf_1, jtf_2, jtf_3, jtf_4) || jcb.getSelectedIndex() == -1) {
				msgErr("빈칸이 있습니다.");
				return;
			}
			try {
				var pre = Connect.Prepared("insert into purchase values(null, ?, ?, ?, ?, ?, '', '', '')");
				Connect.PreparedSet(pre, no, ano, jcb.getSelectedIndex()+1, Integer.parseInt(jtf_3.getText()), Integer.parseInt(jtf_4.getText()));
				pre.execute();
				msgInfo("물품이 정상적으로 등록되었습니다.");
				Register.this.dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
