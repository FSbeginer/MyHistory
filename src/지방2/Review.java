package 지방2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Review extends BF {

	private JPanel contentPane;
	JLabel jl;
	JLabel jl_1;
	JPanel jp;
	JLabel jl_2;
	JLabel jl_3;
	JLabel jl_4;
	JScrollPane jsp;
	JTextArea textArea;
	JButton jb;
	JComboBox comboBox;
	JComboBox comboBox_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Review frame = new Review(1);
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
	int puno;
	public Review(int puno) {
		this.puno = puno;
		setTitle("\uB9AC\uBDF0 \uB4F1\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 674, 435);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("");
		jl.setBounds(12, 25, 248, 313);
		contentPane.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setFont(new Font("맑은 고딕", Font.BOLD, 16));
		jl_1.setBounds(272, 25, 336, 41);
		contentPane.add(jl_1);
		
		jp = new JPanel();
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(272, 73, 248, 50);
		contentPane.add(jp);
		jp.setLayout(new GridLayout(1, 0, 0, 0));
		
		jl_2 = new JLabel("\uC0C1\uC704 \uCE74\uD14C\uACE0\uB9AC");
		jl_2.setBounds(272, 136, 131, 34);
		contentPane.add(jl_2);
		
		jl_3 = new JLabel("\uD558\uC704 \uCE74\uD14C\uACE0\uB9AC");
		jl_3.setBounds(272, 180, 131, 34);
		contentPane.add(jl_3);
		
		jl_4 = new JLabel("\uB9AC\uBDF0 \uC4F0\uAE30");
		jl_4.setBounds(272, 242, 57, 15);
		contentPane.add(jl_4);
		
		jsp = new JScrollPane();
		jsp.setBounds(272, 275, 363, 70);
		contentPane.add(jsp);
		
		textArea = new JTextArea();
		textArea.setLineWrap(true);
		jsp.setViewportView(textArea);
		
		jb = new JButton("\uC800\uC7A5");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(538, 363, 97, 23);
		contentPane.add(jb);
		
		comboBox = new JComboBox();
		comboBox.setBounds(383, 136, 148, 34);
		contentPane.add(comboBox);
		
		comboBox_1 = new JComboBox();
		comboBox_1.setBounds(383, 180, 148, 34);
		contentPane.add(comboBox_1);
		load();
		setBlues(jb);
	}
	private void load() {
		try {
			var rs = res("select * from purchase pu join productlist p using(p_no) join subcategory sb using(sb_no) join category c using(c_no) where pu_no = "+puno);
			rs.next();
			jl.setIcon(getIcon(rs.getBytes("p_img"), jl.getWidth(), jl.getHeight()));
			jl_1.setText(rs.getString("p_name"));
			comboBox.addItem(rs.getString("c_name"));
			comboBox_1.addItem(rs.getString("sb_name"));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		int[] path = {1,3,2};
				
		for (int i = 0; i < 5; i++) {
			int idx = i;
			jls[i] = new JLabel();
			jls[i].setVisible(false);
			jls[i].setIcon(getIcon("별점이미지/1.jpg", 45, 45));
			jls[i].addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					count[idx] = Math.min(1, count[idx]+0.5);
					jls[idx].setIcon(getIcon("별점이미지/"+path[(int) (count[idx]*2)]+".jpg", 45, 45));
					if(count[idx]==1) {
						jls[Math.min(idx+1, 4)].setVisible(true);
					}
				}
			});
			jp.add(jls[i]);
		}
		jls[0].setVisible(true);
	}
	JLabel[] jls = new JLabel[5];
	double[] count = {0,0,0,0,0}; 
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var txt = textArea.getText();
			if(txt.isBlank()) {
				msgErr("빈칸이 있습니다.");
				return;
			}
			try {
				var pre = pre("insert into review values(0, ?, ?, ?)");
				double sum = 0;
				for (int i = 0; i < count.length; i++) {
					sum += count[i];
				}
				preSet(pre, puno, txt, sum);
				pre.execute();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
			msgInfo("리뷰가 저장되었습니다.");
			cnt = fs.size()-1;
			dispose();
		}
	}
}
