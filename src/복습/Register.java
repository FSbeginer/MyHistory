package 복습;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.Random;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Register extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JPanel jp;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel jl_6;
	private JLabel jl_7;
	private JTextField jtf_1;
	private JTextField jtf_2;
	private JTextField jtf_3;
	private JTextField jtf_4;
	private JTextField jtf_5;
	private JButton jb;
	private JButton jb_1;
	private JComboBox jcb;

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
		setBounds(100, 100, 452, 402);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel(getIcon("./datafiles/logo.png",30,30));
		jl.setBounds(12, 0, 34, 31);
		contentPane.add(jl);
		
		jl_1 = new JLabel("\uD574\uC678 \uC9C1\uAD6C \uBB3C\uD488\uB4F1\uB85D");
		jl_1.setBounds(58, 0, 129, 31);
		contentPane.add(jl_1);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(23, 70, 105, 187);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(6, 1, 0, 0));
		
		jl_2 = new JLabel("\uC885\uB958");
		jp.add(jl_2);
		
		jl_3 = new JLabel("\uC0C1\uD488\uAC00\uACA9");
		jp.add(jl_3);
		
		jl_4 = new JLabel("\uC218\uB7C9");
		jp.add(jl_4);
		
		jl_5 = new JLabel("\uAD00\uB9AC\uC790 \uC120\uD0DD");
		jp.add(jl_5);
		
		jl_6 = new JLabel("\uC911\uB7C9");
		jp.add(jl_6);
		
		jl_7 = new JLabel("\uD569\uACC4");
		jp.add(jl_7);
		
		jtf_1 = new JTextField();
		jtf_1.setColumns(10);
		jtf_1.setBounds(140, 101, 215, 21);
		contentPane.add(jtf_1);
		
		jtf_2 = new JTextField();
		jtf_2.addKeyListener(new Jtf_2KeyListener());
		jtf_2.setColumns(10);
		jtf_2.setBounds(140, 132, 215, 21);
		contentPane.add(jtf_2);
		
		jtf_3 = new JTextField();
		jtf_3.setEditable(false);
		jtf_3.setColumns(10);
		jtf_3.setBounds(140, 168, 215, 21);
		contentPane.add(jtf_3);
		
		jtf_4 = new JTextField();
		jtf_4.setColumns(10);
		jtf_4.setBounds(140, 199, 215, 21);
		contentPane.add(jtf_4);
		
		jtf_5 = new JTextField();
		jtf_5.setEditable(false);
		jtf_5.setColumns(10);
		jtf_5.setBounds(140, 230, 215, 21);
		contentPane.add(jtf_5);
		
		jb = new JButton("\uBCC0\uACBD");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(364, 167, 60, 23);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uB4F1\uB85D");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(23, 288, 334, 31);
		contentPane.add(jb_1);
		
		setButton(contentPane);
		
		jcb = new JComboBox();
		jcb.setBounds(140, 70, 215, 21);
		contentPane.add(jcb);
		
		load();
		showPage();
	}

	private void load() {
		try (var rs = Connect.getRes("select * from type")) {
			while(rs.next()) {
				jcb.addItem(rs.getString("name")+"("+rs.getString("percent")+")");
			}
			randomAdmin();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	int ano;
	private void randomAdmin() {
		Random r = new Random();
		try (var rs = Connect.getRes("select * from admin where ano = "+(r.nextInt(6)+1))) {
			rs.next();
			ano = rs.getInt("ano");
			jtf_3.setText(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			randomAdmin();
		}
	}
	private class Jtf_2KeyListener extends KeyAdapter {
		@Override
		public void keyPressed(KeyEvent e) {
			if(e.getKeyCode() == KeyEvent.VK_ENTER) {
				try {
					var price = Integer.parseInt(jtf_1.getText());
					var cnt = Integer.parseInt(jtf_2.getText());
					jtf_5.setText(price*cnt+"");
				} catch (Exception e1) {
					msgErr("숫자만 입력 가능합니다.");
					jtf_1.setText("");
					jtf_2.setText("");
				}
			}
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			try {
				Connect.execute("insert into purchase values(0, "+uno+", "+ano+", "+(jcb.getSelectedIndex()+1)+", "+jtf_4.getText()+", "+jtf_1.getText()+", '', '', '')");
				Connect.execute("insert into notpay values(0, (select pno from purchase order by pno desc limit 1), 0)");
				msgInfo("물품이 정상적으로 등록되었습니다.");
				Register.this.dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
