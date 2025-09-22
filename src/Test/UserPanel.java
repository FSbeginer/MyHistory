package Test;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Font;
import java.sql.SQLException;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UserPanel extends JPanel {
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JButton jb;
	private JButton jb_1;
	int pno;
	/**
	 * Create the panel.
	 */
	public UserPanel(int pno) {
		this.pno = pno;
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		this.setSize(new Dimension(280, 150));
		setLayout(null);
		
		jl = new JLabel("");
		jl.setBounds(12, 10, 80, 68);
		add(jl);
		
		jl_1 = new JLabel("New label");
		jl_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_1.setBounds(104, 8, 100, 15);
		add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_2.setBounds(104, 24, 174, 15);
		add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_3.setBounds(104, 45, 174, 15);
		add(jl_3);
		
		jl_4 = new JLabel("New label");
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_4.setBounds(104, 63, 174, 15);
		add(jl_4);
		
		jb = new JButton("\uB0A9\uBD80 \uB3C5\uCD09");
		jb.addActionListener(new JbActionListener());
		jb.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 10));
		jb.setBounds(134, 110, 97, 23);
		add(jb);
		
		jb_1 = new JButton("\uACC4\uC0B0\uD558\uAE30");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 10));
		jb_1.setBounds(12, 110, 97, 23);
		add(jb_1);
		
		BF.setButton(this);
		
		jl_5 = new JLabel("\uAD00\uC138 : 10%");
		jl_5.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 11));
		jl_5.setBounds(104, 85, 174, 15);
		add(jl_5);
		load();
	}
	int uno;
	private JLabel jl_5;
	
	private void load() {
		try (var rs = Connect.res("select p.*, u.name as uname, t.*, i.nick from purchase p join user u using(uno) join type t using(tno) join information i using(uno) where pno = "+pno)) {
			rs.next();
			uno = rs.getInt("uno");
			jl.setIcon(BF.getIcon("./datafiles/È¸¿ø/"+uno+".jpg", 65, 65));
			jl_1.setText(rs.getString("uname")+"´Ô");
			jl_2.setText("´Ð³×ÀÓ : "+rs.getString("nick"));
			jl_3.setText("¹°Ç°Á¾·ù : "+rs.getString("name"));
			jl_4.setText("°ü¼¼ : "+BF.numberFormat(rs.getLong("tar")));
			jl_5.setText("ºÎ°¡¼¼ : "+BF.numberFormat(rs.getLong("vat")));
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
