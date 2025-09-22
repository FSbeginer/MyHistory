package Test;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.border.LineBorder;
import javax.swing.JButton;
import java.awt.Font;
import java.sql.SQLException;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminPanel extends JPanel {
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JButton jb;
	private JButton jb_1;
	int pno;
	
	/**
	 * Create the panel.
	 */
	public AdminPanel(int pno) {
		this.pno = pno;
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		this.setSize(205, 241);
		setLayout(null);
		
		jl = new JLabel("New label");
		jl.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 12));
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 0, 181, 35);
		add(jl);
		
		jl_1 = new JLabel("");
		jl_1.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_1.setBounds(0, 45, 205, 86);
		add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_2.setBounds(10, 141, 116, 15);
		add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_3.setBounds(10, 166, 116, 15);
		add(jl_3);
		
		jl_4 = new JLabel("New label");
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_4.setBounds(10, 191, 116, 15);
		add(jl_4);
		
		jl_5 = new JLabel("New label");
		jl_5.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_5.setBounds(10, 216, 116, 15);
		add(jl_5);
		
		jb = new JButton("\uB3C5\uCD09\uD558\uAE30");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jb.setBounds(121, 212, 72, 23);
		add(jb);
		
		jb_1 = new JButton("\uACC4\uC0B0\uD558\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jb_1.setBounds(121, 176, 72, 23);
		add(jb_1);
		
		load();
		BF.setButton(this);
	}
	
	int uno;
	
	private void load() {
		try (var rs = Connect.res("select p.*, u.name as uname, t.* from purchase p join user u using(uno) join type t using(tno) where pno = "+pno)) {
			rs.next();
			uno = rs.getInt("uno");
			var name = rs.getString("uname");
			jl.setText(name.trim()+"´Ô");
			jl_1.setIcon(BF.getIcon("./datafiles/Á¾·ù/"+rs.getInt("tno")+".jpg"));
			jl_2.setText("¹°Ç° Ç°¸ñ : "+rs.getString("name"));
			jl_3.setText("°ü¼¼À² : "+rs.getString("percent"));
			jl_4.setText("ºÎ°¡¼¼À² : 10%");
			jl_5.setText("Áß·® : "+rs.getInt("weight")+"kg");
			if(rs.getLong("tar")!=0) {
				jb_1.setVisible(false);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var form = new Calculate(uno, pno);
			form.setLocationRelativeTo(null);
			form.setVisible(true);
			BF.frames.add(form);
			AdminMain.f.setVisible(false);
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if(jb_1.isVisible()) {
				BF.msgErr("ÇØ´ç È¸¿øÀÇ °è»êÀ» ¸ÕÀú ÁøÇàÇØÁÖ¼¼¿ä.");
				return;
			}
			AdminMain.dunning(pno, uno);
		}
	}
}
