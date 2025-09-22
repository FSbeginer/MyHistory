package 전북2과제;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.Arrays;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.border.LineBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JLayeredPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Payment extends BaseFrame {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JButton jb;
	private JPasswordField jpf;
	int[] card;
	int cpw;
	int selectedNo = -1;
	private JLayeredPane layeredPane;
	int pno;
	
	public static void main(String[] args) {
		new Payment(1);
	}

	public Payment(int pno) {
		this.pno = pno;
		FontUI.SetDefaultFont(new FontUIResource("맑은 고딕", Font.PLAIN, 12));
		setTitle("\uB0A9\uBD80");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 542, 452);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uB0A9\uBD80\uD558\uAE30");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(44, 10, 436, 42);
		contentPane.add(jl);
		
		jl_2 = new JLabel("\uC774\uC900\uD638\uB2D8\uC774 \uB0B4\uC57C\uD560 \uAD00\uC138 \uC5B4\uCA4C\uAD6C");
		jl_2.setBounds(36, 261, 385, 72);
		contentPane.add(jl_2);
		
		
		jb = new JButton("\uACB0\uC81C");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(364, 354, 74, 35);
		contentPane.add(jb);
		
		jpf = new JPasswordField();
		jpf.setHorizontalAlignment(SwingConstants.CENTER);
		jpf.setEchoChar('*');
		jpf.setBounds(87, 354, 265, 35);
		contentPane.add(jpf);
		
		setButton(contentPane);
		
		layeredPane = new JLayeredPane();
		layeredPane.setBounds(12, 62, 502, 189);
		contentPane.add(layeredPane);
		
		jl_1 = new JLabel("");
		jl_1.setBounds(32, 0, 296, 187);
		layeredPane.add(jl_1);
		jl_1.setVisible(false);
		jl_1.setBorder(new LineBorder(new Color(0, 0, 0)));
		getData();
		load();
		Show();
	}

	private void getData() {
		try (var rs = Connect.Prepared("select * from information where uno = '"+1+"'").executeQuery()) {
			rs.next();
			var c = rs.getString("card").trim().split(",");
			card = Arrays.stream(c).mapToInt(Integer::parseInt).toArray();
			cpw = rs.getInt("cardpw");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void load() {
		int i = 0;
		for (int no : card) {
			CardLabel lbl = new CardLabel(i);
			i++;
		}
		try (var rs = Connect.Prepared("select * from purchase where pno = "+pno).executeQuery()) {
			rs.next();
			jl_2.setText("<html>"+uName+"님이 내야할 관세는 <span style = 'font-weight:bold'>"+NumberFormat(rs.getLong("tar"))+"</span>원이고,<br> 부가세는 <span style = 'font-weight:bold'>"+NumberFormat(rs.getLong("vat"))+"원</span> 입니다.<br><font color = blue>운송료 포함 총 금액 : </font><span style = 'font-weight:bold'>"+NumberFormat(getLong(rs.getString("hap")))+"원</span></html>");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	class CardLabel extends JLabel {
		int idx;
		public CardLabel(int i) {
			idx = i;
			setSize(jl_1.getWidth(), jl_1.getHeight());
			setLocation(jl_1.getX() + 40 * i, jl_1.getY());
			setBorder(new LineBorder(Color.black));
			setIcon(BaseFrame.getIcon("./datafiles/card/"+(i+1)+".png", jl_1.getWidth(), jl_1.getHeight()));
			addMouseListener(new MouseAdapter() {
				public void mousePressed(MouseEvent e) {
					var label = (JLabel)e.getSource();
					if(getX() != jl_1.getX() + 40*idx)
						label.setLocation(jl_1.getX() + 40*idx, jl_1.getY());
					else
						label.setLocation(jl_1.getX()-20, jl_1.getY());
					selectedNo = idx;
				}
			});
			layeredPane.add(this, Integer.valueOf(i));
		}
	}
	
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var pw = new String(jpf.getPassword());
			if(selectedNo == -1) {
				msgErr("결제할 카드를 선택해주세요.");
				return;
			}
			if(pw.isBlank()) {
				msgErr("카드 비밀번호를 입력해주세요.");
				return;
			}
			if(Integer.parseInt(pw) != cpw) {
				msgErr("패스워드가 올바르지 않습니다.");
				return;
			}
			try {
				Connect.stmt.execute("update notpay set whether = 1 where pno = "+pno);
				Connect.stmt.execute("delete from dunning where pno = "+pno);
				msgInfo("납부가 완료되었습니다.");
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
