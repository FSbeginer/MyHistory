import java.awt.EventQueue;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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
import javax.swing.JPasswordField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLayeredPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Payment extends BF {

	private JPanel contentPane;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JPasswordField jpf;
	private JButton jb;

	int cno = -1;
	String cardpw;
	private JLayeredPane layeredPane;
	int pno;
	
	public Payment(int pno) {
		this.pno = pno;
		setTitle("\uB0A9\uBD80");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 478);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		jl = new JLabel("\uB0A9\uBD80\uD558\uAE30");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 10, 410, 39);
		contentPane.add(jl);

		jl_2 = new JLabel();
		jl_2.setBounds(23, 278, 376, 76);
		contentPane.add(jl_2);

		jpf = new JPasswordField();
		jpf.setHorizontalAlignment(SwingConstants.CENTER);
		jpf.setEchoChar('*');
		jpf.setBounds(95, 370, 141, 27);
		contentPane.add(jpf);

		jb = new JButton("\uACB0\uC81C");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(248, 370, 67, 27);
		contentPane.add(jb);

		setButton(contentPane);

		layeredPane = new JLayeredPane();
		layeredPane.setBounds(0, 59, 434, 209);
		contentPane.add(layeredPane);

		jl_1 = new JLabel("");
		jl_1.setBounds(35, 10, 311, 163);
		layeredPane.add(jl_1);
		load();
	}

	private void load() {
		int[] card = null;
		long tar, vat, hap;
		try (var rs = Connect.result("select * from information i join purchase p using(uno) where uno = " + uno+" and pno = "+pno)) {
			rs.next();
			card = Arrays.stream(rs.getString("card").split(",")).mapToInt(Integer::parseInt).toArray();
			cardpw = rs.getString("cardpw");
			for (int i = 0; i < card.length; i++) {
				Card jl = new Card(i);
				clist.add(jl);
				layeredPane.add(jl, Integer.valueOf(i));
			}
			tar = rs.getLong("tar");
			vat = rs.getLong("vat");
			hap = getLong(rs.getString("hap"));
			jl_2.setText("<html>"+uname+"님이 내야할 관세는 <span style = 'font-weight:bold'>"+numberFormat(tar)+"원</span>이고,<br>부가세는 <span style = 'font-weight:bold'>"+numberFormat(vat)+"원</span> 입니다.<br><font color=blue>운송료 포함 총 금액 : </font><span style = 'font-weight:bold'>"+numberFormat(hap)+"원");
		} catch (SQLException e) {
			e.printStackTrace();
		}

		
	}

	public ArrayList<Card> clist = new ArrayList<>();
	class Card extends JLabel {
		int i;
		public Card(int i) {
			this.i = i;
			this.setSize(jl_1.getSize());
			this.setLocation(jl_1.getLocation().x + (40 * i), jl_1.getLocation().y);
			this.setIcon(new ImageIcon(new ImageIcon("./datafiles/card/" + (i + 1) + ".png").getImage()
					.getScaledInstance(getWidth(), getHeight(), 4)));
			addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int x = Card.this.getX();
					if (x != jl_1.getX() + 40 * i) {
						reset();
					} else {
						clist.stream().forEach(Card::reset);
						setLocation(jl_1.getX() - 20, getY());
						cno = i + 1;
					}
				}
			});
		}
		
		public void reset() {
			setLocation(jl_1.getX() + 40 * i, getY());
			cno = -1;
			System.out.println("i : "+i+", 초기화");
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(cno==-1) {
				msgErr("결제할 카드를 선택해주세요.");
				return;
			}
			var pw = new String(jpf.getPassword());
			if(pw.isBlank()) {
				msgErr("카드 비밀번호를 입력해주세요.");
				return;
			}
			if(!pw.equals(cardpw)) {
				msgErr("패스워드가 올바르지 않습니다.");
				return;
			}
				
			try {
				Connect.execute("update notpay set whether = 1 where pno = "+pno);
				Connect.execute("delete from dunning where pno = "+pno);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
			Payment.this.dispose();
		}
	}
}
