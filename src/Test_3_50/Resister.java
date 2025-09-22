package Test_3_50;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.sql.SQLException;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Resister extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel jl_6;
	private JLabel jl_7;
	private JButton jb;
	private JComboBox jcb;
	private JTextField jtf;
	private JTextField jtf_1;
	private JTextField jtf_2;
	private JTextField jtf_3;
	private JTextField jtf_4;
	private JButton jb_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Resister frame = new Resister();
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
	public Resister() {
		setTitle("\uBB3C\uD488\uB4F1\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 445);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uD574\uC678 \uC9C1\uAD6C \uBB3C\uD488\uB4F1\uB85D");
		jl.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 14));
		jl.setBounds(58, 10, 237, 32);
		contentPane.add(jl);
		
		jl_1 = new JLabel(getIcon("./datafiles/logo.png", 30, 30));
		jl_1.setBounds(12, 10, 34, 32);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("\uC885\uB958");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_2.setBounds(27, 85, 95, 32);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uC0C1\uD488\uAC00\uACA9");
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_3.setBounds(27, 127, 95, 32);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uC218\uB7C9");
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_4.setBounds(27, 169, 95, 32);
		contentPane.add(jl_4);
		
		jl_5 = new JLabel("\uAD00\uB9AC\uC790 \uC120\uD0DD");
		jl_5.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_5.setBounds(27, 211, 95, 32);
		contentPane.add(jl_5);
		
		jl_6 = new JLabel("\uC911\uB7C9");
		jl_6.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_6.setBounds(27, 253, 95, 32);
		contentPane.add(jl_6);
		
		jl_7 = new JLabel("\uD569\uACC4");
		jl_7.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_7.setBounds(27, 295, 95, 32);
		contentPane.add(jl_7);
		
		jb = new JButton("\uB4F1\uB85D");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jb.setBounds(27, 354, 345, 32);
		contentPane.add(jb);
		
		jcb = new JComboBox();
		jcb.setBounds(121, 85, 199, 32);
		contentPane.add(jcb);
		
		jtf = new JTextField();
		jtf.addKeyListener(new JtfKeyListener());
		jtf.setBounds(120, 127, 200, 32);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jtf_1 = new JTextField();
		jtf_1.addKeyListener(new Jtf_1KeyListener());
		jtf_1.setColumns(10);
		jtf_1.setBounds(121, 169, 200, 32);
		contentPane.add(jtf_1);
		
		jtf_2 = new JTextField();
		jtf_2.setEditable(false);
		jtf_2.setColumns(10);
		jtf_2.setBounds(121, 211, 200, 32);
		contentPane.add(jtf_2);
		
		jtf_3 = new JTextField();
		jtf_3.setColumns(10);
		jtf_3.setBounds(121, 253, 200, 32);
		contentPane.add(jtf_3);
		
		jtf_4 = new JTextField();
		jtf_4.setEditable(false);
		jtf_4.setColumns(10);
		jtf_4.setBounds(121, 295, 200, 32);
		contentPane.add(jtf_4);
		
		jb_1 = new JButton("\uBCC0\uACBD");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jb_1.setBounds(337, 211, 74, 32);
		contentPane.add(jb_1);
		
		setButton(contentPane);
		load();
	}

	private void load() {
		try (var rs = Connect.res("select * from type t")) {
			while(rs.next()) {
				jcb.addItem(rs.getString("name")+"("+rs.getString("percent")+")");
			}
			radmin();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	int ano = -1;
	
	private void radmin() {
		Random r = new Random();
		try (var rs = Connect.res("select * from admin where ano = "+(r.nextInt(6)+1))) {
			rs.next();
			ano = rs.getInt("ano");
			jtf_2.setText(rs.getString("name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			radmin();
		}
	}
	private class Jtf_1KeyListener extends KeyAdapter {
		int txtLen;
		@Override
		public void keyPressed(KeyEvent e) {
			if(e.getKeyCode()==e.VK_ENTER) {
				update();
			}
			txtLen = jtf_1.getText().length();
		}
		@Override
		public void keyReleased(KeyEvent e) {
			if(e.getKeyCode()==e.VK_ENTER)
				return;
			else if(txtLen<jtf_1.getText().length()&&!jtf_4.getText().equals("")) {
				update();
			}
			else if(txtLen>jtf.getText().length()) {
				jtf_4.setText("");
			}
		}
	}
	private class JtfKeyListener extends KeyAdapter {
		int txtLen;
		@Override
		public void keyPressed(KeyEvent e) {
			txtLen = jtf.getText().length();
		}
		@Override
		public void keyReleased(KeyEvent e) {
			if(txtLen<jtf.getText().length()&&!jtf_4.getText().equals("")) {
				update();
			}
			else if(txtLen>jtf.getText().length()) {
				jtf_4.setText("");
			}
		}
	}
	private void update() {
		try {
			long price = Long.parseLong(jtf.getText());
			int amount = Integer.parseInt(jtf_1.getText());
			long hap = price * amount;
			jtf_4.setText(hap+"");
		} catch (NumberFormatException e1) {
			msgErr("¼ýÀÚ¸¸ ÀÔ·Â °¡´ÉÇÕ´Ï´Ù.");
			jtf.setText("");
			jtf_1.setText("");
			jtf_4.setText("");
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(isEmpty(jtf,jtf_1,jtf_2,jtf_3,jtf_4))
				return;
			try (var pre = Connect.pre("insert into purchase values(0, ?, ?, ?, ?, ?, '','','')")) {
				Connect.preSet(pre, uno, ano, jcb.getSelectedIndex()+1, jtf_1.getText(), jtf.getText());
				pre.execute();
				Connect.execute("insert into notpay values(0, (select pno from purchase order by pno desc limit 1), 0)");
				msgInfo("¹°Ç°ÀÌ Á¤»óÀûÀ¸·Î µî·ÏµÇ¾ú½À´Ï´Ù.");
				Resister.this.dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
