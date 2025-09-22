package Test_3_50;

import java.awt.EventQueue;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.border.LineBorder;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.JLayeredPane;

public class Payment extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel dummy;
	private JLabel jl_1;
	private JButton jb;
	private JPasswordField jpf;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Payment frame = new Payment(2);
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
	int pno;
	
	public Payment(int pno) {
		this.pno = pno;
		setTitle("\uB0A9\uBD80");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 527, 484);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl = new JLabel("\uB0A9\uBD80\uD558\uAE30");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 10, 487, 45);
		contentPane.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_1.setBounds(22, 278, 460, 113);
		contentPane.add(jl_1);
		
		jb = new JButton("\uACB0\uC81C");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(306, 401, 74, 23);
		contentPane.add(jb);
		
		jpf = new JPasswordField();
		jpf.setEchoChar('*');
		jpf.setBounds(145, 402, 149, 22);
		contentPane.add(jpf);
		
		setButton(contentPane);
		
		layeredPane = new JLayeredPane();
		layeredPane.setBounds(12, 65, 487, 203);
		contentPane.add(layeredPane);
		
		dummy = new JLabel("");
		dummy.setBounds(38, 10, 299, 183);
		layeredPane.add(dummy);
		dummy.setVisible(false);
		dummy.setBorder(new LineBorder(new Color(0, 0, 0)));
		
		load();
	}
	
	long tar, vat, hap;
	String cpw;
	int cno = -1;
	private JLayeredPane layeredPane;
	
	private void load() {
		try (var rs = Connect.res("select * from purchase p join information i using(uno) where pno = " + pno )) {
			rs.next();
			tar = rs.getLong("tar");
			vat = rs.getLong("vat");
			hap = getLong(rs.getString("hap"));
			cpw = rs.getString("cardpw").trim();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		jl_1.setText("<html>"+uname+"님이 내야할 관세는 <span style = 'font-weight:bold'>"+numberFormat(tar)+"원</span>이고,<br>부가세는 <span style = 'font-weight:bold'>"+numberFormat(vat)+"원</span>입니다.<br><font color = blue>운송료 포함 총 금액 : </font><span style = 'font-weight:bold'>"+numberFormat(hap)+"원");
		
		setCard();
	}
	private void setCard() {
		try (var rs = Connect.res("select * from information i where uno = "+uno)) {
			rs.next();
			int[] cnos = Arrays.stream(rs.getString("card").split(",")).mapToInt(Integer::parseInt).toArray();
			for (int i = 0; i < cnos.length; i++) {
				CardLabel card = new CardLabel(i, cnos[i]);
				cards.add(card);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			String pw = new String(jpf.getPassword());
			if(cno == -1) {
				msgErr("결제할 카드를 선택해주세요.");
				return;
			}
			else if(pw.isEmpty()) {
				msgErr("카드 비밀번호를 입력해주세요.");
				return;
			}
			else if(!pw.equals(cpw)) {
				msgErr("패스워드가 올바르지 않습니다.");
				return;
			}
			try {
				Connect.execute("update notpay set whether = 1 where pno = " + pno);
				Connect.execute("delete from dunning where pno = "+pno);
				msgInfo("납부가 완료되었습니다.");
				Payment.this.dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
	
	ArrayList<CardLabel> cards = new ArrayList<>();
	
	class CardLabel extends JLabel {
		int idx;
		public CardLabel(int idx, int no) {
			this.idx = idx;
			var size = dummy.getSize();
			var point = dummy.getLocation();
			this.setLocation(point.x+(40*idx), point.y);
			this.setSize(size);
			this.setIcon(new ImageIcon(new ImageIcon("./datafiles/card/"+no+".png").getImage().getScaledInstance(size.width, size.height, 4)));
			this.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					var nowX = CardLabel.this.getX();
					var nowY = CardLabel.this.getX();
					if(nowX != 0) {
						reset();
						CardLabel.this.setLocation(0, point.y);
						cno = idx+1;
					} else {
						CardLabel.this.setLocation(point.x+(40*idx), point.y);		
						cno=-1;
					}
				}
			});
			layeredPane.add(this, Integer.valueOf(idx));
		}
		
		public void reset() {
			cards.stream().forEach(x->x.setLocation(dummy.getX()+(40*x.idx), dummy.getY()));
			cno = -1;
		}
	}
}
