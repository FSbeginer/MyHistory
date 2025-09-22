import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.Random;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Register extends BF {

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

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Register frame = new Register();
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
	public Register() {
		setTitle("\uBB3C\uD488\uB4F1\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 473, 453);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel(getIcon("./datafiles/logo.png", 30, 30));
		jl.setBounds(12, 0, 31, 31);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uD574\uC678 \uC9C1\uAD6C \uBB3C\uD488\uB4F1\uB85D");
		jl_1.setBounds(47, 0, 143, 31);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uC885\uB958");
		jl_2.setBounds(47, 75, 114, 31);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uC0C1\uD488\uAC00\uACA9");
		jl_3.setBounds(47, 116, 114, 31);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uC218\uB7C9");
		jl_4.setBounds(47, 157, 114, 31);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("\uAD00\uB9AC\uC790 \uC120\uD0DD");
		jl_5.setBounds(47, 198, 114, 31);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("\uC911\uB7C9");
		jl_6.setBounds(47, 239, 114, 31);
		contentPane.add(jl_6);
		
		jl_7 = new JLabel("\uD569\uACC4");
		jl_7.setBounds(47, 280, 114, 31);
		contentPane.add(jl_7);
		
		jcb = new JComboBox();
		jcb.setBounds(173, 75, 192, 27);
		contentPane.add(jcb);
		
		jtf = new JTextField();
		jtf.addKeyListener(new JtfKeyListener());
		jtf.setBounds(173, 116, 192, 26);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.addKeyListener(new Jtf_1KeyListener());
		jtf_1.setColumns(10);
		jtf_1.setBounds(173, 159, 192, 26);
		contentPane.add(jtf_1);
		
		jtf_2 = new JTextField();
		jtf_2.setColumns(10);
		jtf_2.setBounds(173, 200, 192, 26);
		contentPane.add(jtf_2);
		
		jtf_3 = new JTextField();
		jtf_3.setColumns(10);
		jtf_3.setBounds(173, 241, 192, 26);
		contentPane.add(jtf_3);
		
		jtf_4 = new JTextField();
		jtf_4.setColumns(10);
		jtf_4.setBounds(173, 282, 192, 26);
		contentPane.add(jtf_4);
		
		jb = new JButton("\uBCC0\uACBD");
		jb.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb.addActionListener(new JbActionListener());
		jb.setBounds(377, 202, 68, 23);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uB4F1\uB85D");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jb_1.setBounds(47, 345, 321, 31);
		contentPane.add(jb_1);
		
		setButton(contentPane);
		load();
	}

	private void load() {
		try (var rs = Connect.result("select * from type")) {
			while(rs.next()) {
				jcb.addItem(rs.getString("name").trim()+"("+rs.getString("percent").trim()+")");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		rAdmin();
	}

	int ano;
	
	private void rAdmin() {
		Random r = new Random();
		try (var rs = Connect.result("select * from admin where ano = "+(r.nextInt(6)+1))) {
			rs.next();
			ano = rs.getInt("ano");
			jtf_2.setText(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private void sum() {
		try {
			long price = Long.parseLong(jtf.getText());
			long quantity = Long.parseLong(jtf_1.getText());
			jtf_4.setText((price*quantity)+"");
		} catch (NumberFormatException e) {
			msgErr("숫자만 입력 가능합니다.");
			jtf.setText("");
			jtf_1.setText("");
		}
	}
	
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			rAdmin();
		}

	}
	private class JtfKeyListener extends KeyAdapter {
		String org;
		@Override
		public void keyPressed(KeyEvent e) {
			org = jtf.getText();
		}
		@Override
		public void keyReleased(KeyEvent e) {
			var now = jtf.getText();
			if(org.length()<now.length()&&!jtf_4.getText().isEmpty()) {
				sum();
			}else {
				jtf_4.setText("");
			}
		}
	}
	private class Jtf_1KeyListener extends KeyAdapter {
		String org;
		@Override
		public void keyPressed(KeyEvent e) {
			org = jtf_1.getText();
		}
		@Override
		public void keyReleased(KeyEvent e) {
			var now = jtf_1.getText();
			if((org.length()<now.length()&&!jtf_4.getText().isEmpty())||e.getKeyCode()==e.VK_ENTER) {
				sum();
			}else {
				jtf_4.setText("");
			}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(isEmpty(jtf, jtf_1, jtf_2, jtf_3, jtf_4))
				return;
			try (var pre = Connect.pre("insert into purchase values(0, ?, ?, ?, ?, ?, '', '', '')")) {
				Connect.preSet(pre, uno, ano, jcb.getSelectedIndex()+1, jtf_3.getText(), jtf_4.getText());
				pre.execute();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			try (var pre = Connect.pre("insert into purchase values(0, ?, ?, ?, ?, ?, '', '', '')")) {
				Connect.preSet(pre, uno, ano, jcb.getSelectedIndex()+1, jtf_3.getText(), jtf_4.getText());
				pre.execute();
				Connect.execute("insert into notpay values(0, (select pno from purchase order by pno desc limit 1), 0)");
				msgInfo("물품이 정상적으로 등록되었습니다.");;
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
