package 전북2과제;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminPanel extends JPanel {
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JLabel jl_6;
	private JButton jb;
	private JButton jb_1;

	int pno;
	int uno;
	boolean Iscal = false;
	/**
	 * Create the panel.
	 */
	public AdminPanel(int no) {
		pno = no;
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setLayout(null);
		
		jl = new JLabel("\uC720\uC800\uC774\uB984");
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 10, 184, 24);
		add(jl);
		
		jl_1 = new JLabel("");
		jl_1.setBorder(new MatteBorder(1, 0, 0, 0, (Color) new Color(0, 0, 0)));
		jl_1.setBounds(12, 36, 184, 9);
		add(jl_1);
		
		jl_2 = new JLabel("");
		jl_2.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_2.setBounds(0, 56, 217, 88);
		add(jl_2);
		
		jl_3 = new JLabel("\uADF8\uAC70");
		jl_3.setBounds(12, 154, 162, 15);
		add(jl_3);
		
		jl_4 = new JLabel("\uADF8\uAC70");
		jl_4.setBounds(12, 179, 162, 15);
		add(jl_4);
		
		jl_5 = new JLabel("\uBD80\uAC00\uC138\uC728 : 10%");
		jl_5.setBounds(12, 204, 96, 15);
		add(jl_5);
		
		jl_6 = new JLabel("\uADF8\uAC70");
		jl_6.setBounds(12, 229, 122, 15);
		add(jl_6);
		
		jb = new JButton("\uACC4\uC0B0\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(109, 200, 97, 23);
		add(jb);
		
		jb_1 = new JButton("\uB3C5\uCD09\uD558\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(109, 246, 97, 23);
		add(jb_1);
		
		BaseFrame.setButton(this);
		check();
		setUI();
	}

	private void setUI() {
	
		try (var rs = Connect.stmt.executeQuery("select t.*, p.*, u.name as userName from type t, purchase p, user u where t.tno = p.tno and p.uno = u.uno and p.pno = " + pno)) {
			rs.next();
			uno = rs.getInt("uno");
			jl.setText(rs.getString("userName").trim()+"님");
			jl_2.setIcon(new ImageIcon(new ImageIcon("./datafiles/종류/"+rs.getInt("tno")+".jpg").getImage().getScaledInstance(jl_2.getWidth(), jl_2.getHeight(), Image.SCALE_SMOOTH)));
			jl_3.setText("물품 품목 : "+rs.getString("name"));
			jl_4.setText("관세율 : "+rs.getString("percent"));
			jl_6.setText("중량 : " + rs.getString("weight")+"kg");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void check() {
		try (var pre = Connect.Prepared("select * from notpay n, purchase p where n.pno = p.pno and p.pno = " + pno)) {
			try(var rs = pre.executeQuery()){
				rs.next();
				if(!rs.getString("hap").trim().isEmpty()) {
					jb.setVisible(false);
					Iscal = true;
				}
			}
		} catch (Exception e) {
		}
	}

	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			BaseFrame.Show(new Calculate(pno, uno));
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(!Iscal) {
				BaseFrame.msgInfo("해당 회원의 계산을 먼저 완료해주세요.");
				return;
			}
			AdminMain.dunning(BaseFrame.no, pno, uno);
		}
	}
}
