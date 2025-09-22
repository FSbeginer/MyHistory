package Test_3_50;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import java.awt.Font;
import java.sql.SQLException;

import javax.swing.border.LineBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculate extends BF {

	private JPanel contentPane;
	private JPanel jp;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JButton jb;
	int pno, uno;
	
	
	public Calculate(int uno, int pno) {
		this.uno = uno;
		this.pno = pno;
		setTitle("\uD574\uC678 \uC9C1\uAD6C \uAD00\uC138 \uACC4\uC0B0\uAE30");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 463);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jp = new JPanel();
		jp.setBorder(new LineBorder(new Color(0, 0, 0)));
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 28, 410, 254);
		contentPane.add(jp);
		jp.setLayout(null);
		
		jl = new JLabel("\uACFC\uC138\uAC00\uACA9");
		jl.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 0, 386, 35);
		jp.add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_1.setBounds(32, 62, 185, 21);
		jp.add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_2.setBounds(32, 105, 185, 21);
		jp.add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_3.setBounds(32, 146, 185, 21);
		jp.add(jl_3);
		
		jl_4 = new JLabel("New label");
		jl_4.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_4.setBounds(32, 184, 185, 21);
		jp.add(jl_4);
		
		jl_5 = new JLabel("\uACC4\uC0B0\uC744 \uC644\uB8CC\uD574\uC8FC\uC2DC\uAE30 \uBC14\uB78D\uB2C8\uB2E4.");
		jl_5.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_5.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl_5.setBounds(12, 309, 410, 67);
		contentPane.add(jl_5);
		
		jb = new JButton("\uACC4\uC0B0\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(12, 386, 410, 30);
		contentPane.add(jb);
		
		setButton(contentPane);
		load();
	}

	String name;
	int weight, trans;
	double percent;
	long price;
	
	private void load() {
		try (var rs = Connect.res("select p.*, t.name as tname, t.percent, u.name from purchase p join type t using(tno) join user u using(uno) where pno = "+pno +" and uno ="+uno)) {
			rs.next();
			name = rs.getString("name").trim();
			weight = rs.getInt("weight");
			percent = Double.parseDouble(rs.getString("percent").replaceAll("%", "").trim());
			price = rs.getLong("price");
			trans = getTrans(weight);
			
			jl.setText("<html>과세가격 <span style = 'font-weight:bold;font-size:13px'>"+numberFormat(price));
			jl_1.setText("물품 품목 : "+rs.getString("tname"));
			jl_2.setText("관세율 : "+rs.getString("percent"));
			jl_3.setText("중량 : "+rs.getString("weight")+"kg");
			jl_4.setText("<html>운송료 : <font color = blue>"+numberFormat(trans));
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			long tar = (long)(price * (percent/100));
			long vat = (long)((tar+price)*0.1);
			long hap = tar + vat + trans;
			jl_5.setText("<html>"+name+"님이 내야할 관세는 <span style = 'font-weight:bold'>"+numberFormat(tar)+"원</span>이고,<br>부가세는 <span style = 'font-weight:bold'>"+numberFormat(vat)+"원</span>입니다.<br><font color = blue>운송료 포함 총 금액 : </font><span style = 'font-weight:bold'>"+numberFormat(hap)+"원");
			try (var pre = Connect.pre("update purchase set tar = ?, vat = ?, hap = ? where pno = ? and uno = ?")) {
				Connect.preSet(pre, tar, vat, hap, pno, uno);
				pre.execute();
				msgInfo("계산이 완료되었습니다.");
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
