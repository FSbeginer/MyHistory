package 지방3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import java.sql.SQLException;

import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SolvedQuestion extends BF {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SolvedQuestion frame = new SolvedQuestion(1);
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
	int cno;
	JLabel jl;
	JLabel jl_1;
	JLabel jl_2;
	JLabel jl_3;
	JScrollPane jsp;
	JTextArea textArea;
	JButton jb;
	public SolvedQuestion(int cno) {
		setTitle("\uBB38\uC81C");
		this.cno = cno;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 590, 468);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("New label");
		jl.setBackground(new Color(0, 0, 0));
		jl.setOpaque(true);
		jl.setForeground(new Color(255, 255, 255));
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 15));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(64, 10, 208, 53);
		contentPane.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setVerticalAlignment(SwingConstants.TOP);
		jl_1.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_1.setBounds(64, 73, 208, 191);
		contentPane.add(jl_1);
		
		jl_2 = new JLabel("");
		jl_2.setVerticalAlignment(SwingConstants.TOP);
		jl_2.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_2.setBounds(295, 10, 220, 254);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uC124\uBA85:");
		jl_3.setBounds(32, 284, 57, 15);
		contentPane.add(jl_3);
		
		jsp = new JScrollPane();
		jsp.setBounds(64, 272, 452, 110);
		contentPane.add(jsp);
		
		textArea = new JTextArea();
		textArea.addKeyListener(new TextAreaKeyListener());
		textArea.setLineWrap(true);
		jsp.setViewportView(textArea);
		
		jb = new JButton("\uB4F1\uB85D\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(418, 392, 97, 23);
		contentPane.add(jb);
		addLogo();
		setGreen(jb);
		load();
	}
	private void load() {
		try (var rs = res("select * from catalog c join user u using(uno) where cno = "+cno)) {
			rs.next();
			jl.setText(rs.getString("name"));
			jl_1.setText("<html>"+rs.getString("questionexplan"));
			jl_2.setIcon(getIcon("question/"+rs.getInt("type")+".jpg", jl_2.getWidth(), jl_2.getHeight()));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var txt = textArea.getText();
			if(txt.isBlank()) {
				msgErr("1글자 이상 텍스트를 입력하세요.");
				return;
			}
			
			if(txt.matches(".*[ㄱ-ㅎㅏ-ㅣ]+.*")) {
				msgErr("완성된 문장으로 등록해주세요.");
				return;
			}
			
			try (var pre = pre("update catalog set explan = ? where cno = ?")) {
				preSet(pre, txt, cno);
				pre.execute();
				msgInfo("답변이 정상적으로 제출되었습니다.");
				dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
	private class TextAreaKeyListener extends KeyAdapter {
		@Override
		public void keyTyped(KeyEvent e) {
			SwingUtilities.invokeLater(new Runnable() {
				@Override
				public void run() {
					var txt = textArea.getText();
					if(txt.length()>300)
						textArea.setText(txt.substring(0,300));
				}
			});
		}
	}
}
