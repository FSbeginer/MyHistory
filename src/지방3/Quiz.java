package 지방3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.border.MatteBorder;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Random;
import java.awt.event.ActionEvent;

public class Quiz extends BF {

	private JPanel contentPane;
	JLabel jl;
	JLabel jl_time;
	JButton jb;
	JLabel jl_que;
	JLabel jl_1;
	JTextField jtf;
	JButton jb_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Quiz frame = new Quiz();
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
	public Quiz() {
		setTitle("\uD034\uC988");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 541, 446);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel(getIcon("icon/coin.png", 45, 45));
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 22));
		jl.setText("Score: 0");
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(89, 10, 339, 52);
		contentPane.add(jl);
		
		jl_time = new JLabel("20s");
		jl_time.setHorizontalAlignment(SwingConstants.CENTER);
		jl_time.setBounds(440, 10, 73, 52);
		contentPane.add(jl_time);
		
		jb = new JButton("\uC0C8\uB85C\uACE0\uCE68");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(118, 72, 257, 34);
		contentPane.add(jb);
		addLogo();
		setWhites(jb);
		
		jl_que = new JLabel("New label");
		jl_que.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_que.setHorizontalAlignment(SwingConstants.CENTER);
		jl_que.setBounds(118, 107, 257, 157);
		contentPane.add(jl_que);
		
		jl_1 = new JLabel("\uC815\uB2F5:");
		jl_1.setHorizontalAlignment(SwingConstants.CENTER);
		jl_1.setBounds(66, 274, 57, 15);
		contentPane.add(jl_1);
		
		jtf = new JTextField();
		jtf.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jtf.setBounds(118, 274, 257, 21);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jb_1 = new JButton("\uD655\uC778");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(387, 270, 81, 23);
		contentPane.add(jb_1);
		setGreen(jb_1);
		question();
		timer();
	}
	private void question() {
		ScriptEngine what =  new ScriptEngineManager().getEngineByName("JavaScript");
		
		
		String que = making();
		while(que.contains("//0"))
			que = making();
		
		try {
			ans = Double.parseDouble(what.eval(que).toString());
			jl_que.setText(que);
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (ScriptException e) {
			e.printStackTrace();
		}
		
	}
	private String making() {
		Random r = new Random();
		var ss = "*,/,-,+".split(",");
		String que = "";
		for (int i = 0; i < 4; i++) {
			que += r.nextInt(10);
			if(i!=3)
				que += ss[r.nextInt(4)];
		}
		return que;
	}
	Thread th;
	private void timer() {
		th = new Thread(new Runnable() {
			
			@Override
			public void run() {
				int time = 20;
				while (time-->0) {
					jl_time.setText(time+"s");
					try {
						th.sleep(1000);
					} catch (InterruptedException e) {
						break;
					}
				}
			}

		});
		th.start();
	}

	double ans;
	int score = 0;
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var txt = jtf.getText();
			if(txt.isBlank()) {
				msgErr("빈칸이 존재합니다.");
				return;
			}
			try {
				double input = Double.parseDouble(txt);
				if(input != ans) {
					throw new NumberFormatException();
				}
				msgInfo("정답입니다.");
				score += 30;
				jl.setText("Score: "+score);
				question();
				try {
					execute("update user set score = score + "+30+ " where uno = "+uno);
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			} catch (NumberFormatException e1) {
				msgErr("오답입니다.");
				jtf.setText("");
				try {
					execute("insert into wrong values(0, "+uno+", '"+jl_que.getText()+"', "+ans+")");
				} catch (SQLException e2) {
					e2.printStackTrace();
				}
			}
			
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			score = 30;
			th.interrupt();
			timer();
			question();
			jl.setText("Score : 0");
			jtf.setText("");
		}
	}
}
