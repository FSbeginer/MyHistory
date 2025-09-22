package 전북2과제;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class Calculate extends BaseFrame {
	private JPanel jp;
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel jl_6;
	private JButton jb;
	int pno;
	int uno;
	private int percent;
	private int price;
	private int transfee;
	
	/**
	 * Launch the application.
	 */

	/**
	 * Create the frame.
	 */
	public Calculate(int pno, int uno) {
		this.pno = pno;
		this.uno = uno;
		setTitle("\uD574\uC678 \uC9C1\uAD6C \uAD00\uC138 \uACC4\uC0B0\uAE30");
		setBounds(100, 100, 450, 470);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		
		jp = new JPanel();
		jp.setBorder(new LineBorder(new Color(0, 0, 0)));
		jp.setBackground(new Color(255, 255, 255));
		jp.setBounds(12, 33, 410, 263);
		getContentPane().add(jp);
		jp.setLayout(null);
		
		jl = new JLabel("\uACFC\uC138\uAC00\uACA9");
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(26, 10, 352, 30);
		jp.add(jl);
		
		jl_1 = new JLabel("\r\n");
		jl_1.setBorder(new MatteBorder(1, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl_1.setBounds(12, 45, 386, 15);
		jp.add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setFont(new Font("맑은 고딕", Font.BOLD, 12));
		jl_2.setBounds(43, 80, 146, 22);
		jp.add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setFont(new Font("맑은 고딕", Font.BOLD, 12));
		jl_3.setBounds(43, 112, 146, 22);
		jp.add(jl_3);
		
		jl_4 = new JLabel("New label");
		jl_4.setFont(new Font("맑은 고딕", Font.BOLD, 12));
		jl_4.setBounds(43, 148, 146, 22);
		jp.add(jl_4);
		
		jl_5 = new JLabel("New label");
		jl_5.setFont(new Font("맑은 고딕", Font.BOLD, 12));
		jl_5.setBounds(43, 181, 146, 22);
		jp.add(jl_5);
		
		jl_6 = new JLabel("\uACC4\uC0B0\uC744 \uC644\uB8CC\uD574\uC8FC\uC2DC\uAE38 \uBC14\uB78D\uB2C8\uB2E4.");
		jl_6.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
		jl_6.setBounds(12, 319, 410, 62);
		getContentPane().add(jl_6);
		
		jb = new JButton("\uACC4\uC0B0\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(12, 391, 410, 30);
		getContentPane().add(jb);
		
		Show();
		setButton((JPanel)this.getContentPane());
		
		getData();
		ui();
	}

	String name;
	
	private void getData() {
		try (var rs = Connect.Prepared("select * from user where uno = "+no).executeQuery()) {
			rs.next();
			name = rs.getString("name");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void ui() {
		String sql = "select * from purchase p join type t on t.tno = p.tno where pno ="+pno;
		try(var rs = Connect.stmt.executeQuery(sql)){
			rs.next();
			price = rs.getInt("price");
			percent = Integer.parseInt(rs.getString("percent").replaceAll("\\%", "").trim());
			transfee = getTransportation(rs.getInt("weight"));
			
			jl.setText("<html>과세가격 <span style = 'font-weight:bold'>"+NumberFormat(price)+"</span></html");
			jl_2.setText("물품 품목:"+rs.getString("name"));
			jl_3.setText("관세율"+rs.getString("percent"));
			jl_4.setText("중량:"+rs.getString("weight")+"kg");
			jl_5.setText("<html>운송료:<font color = blue>"+NumberFormat(transfee)+"</font><html>");
		} catch (Exception e) {
			
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			long tar = (long)((long)price * percent/100.0);
			long vat = Math.round((double)((tar+price)*0.1));
			long hap = vat+tar+transfee;
			jl_6.setText("<html>"+name.trim()+"님이 내야할 관세는 <span style = 'font-weight:bold'>"+NumberFormat(tar)+"원</span>이고,<br>부가세는 <span style = 'font-weight:bold'>"+NumberFormat(vat)+"원</span> 입니다.<br><font color = blue>운송료 포함 총 금액 :</font><span style = 'font-weight:bold'>"+ NumberFormat(hap)+"원</span></html>");
			try {
				Connect.stmt.execute("update purchase set tar = "+tar+", vat = "+vat+", hap ="+hap+" where uno = "+uno+" and pno = "+pno);
				msgInfo("계산이 완료되었습니다.");
			} catch (Exception e2) {
			}
		}
	}
}
