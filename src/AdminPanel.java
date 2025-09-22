import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.border.LineBorder;
import javax.swing.JButton;
import java.awt.Font;

public class AdminPanel extends JPanel {
	private JLabel jl;
	private JLabel jl_1;
	private JLabel jl_2;
	private JLabel jl_3;
	private JLabel jl_4;
	private JLabel jl_5;
	private JButton jb;
	private JButton jb_1;

	/**
	 * Create the panel.
	 */
	public AdminPanel() {
		setBorder(new LineBorder(new Color(0, 0, 0)));
		setBackground(new Color(255, 255, 255));
		setLayout(null);
		
		jl = new JLabel("New label");
		jl.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(0, 0, 0)));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(12, 10, 176, 29);
		add(jl);
		
		jl_1 = new JLabel("");
		jl_1.setBounds(0, 49, 200, 65);
		add(jl_1);
		
		jl_2 = new JLabel("New label");
		jl_2.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_2.setBounds(12, 124, 116, 15);
		add(jl_2);
		
		jl_3 = new JLabel("New label");
		jl_3.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_3.setBounds(12, 149, 116, 15);
		add(jl_3);
		
		jl_4 = new JLabel("\uBD80\uAC00\uC138\uC728 : 10%");
		jl_4.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_4.setBounds(12, 174, 116, 15);
		add(jl_4);
		
		jl_5 = new JLabel("New label");
		jl_5.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 9));
		jl_5.setBounds(12, 199, 116, 15);
		add(jl_5);
		
		jb = new JButton("\uACC4\uC0B0\uD558\uAE30");
		jb.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 10));
		jb.setBounds(101, 158, 87, 23);
		add(jb);
		
		jb_1 = new JButton("\uB3C5\uCD09\uD558\uAE30");
		jb_1.setFont(new Font("¸¼Àº °íµñ", Font.PLAIN, 10));
		jb_1.setBounds(101, 195, 87, 23);
		add(jb_1);

		load();
		BF.setButton(this);
	}

	private void load() {
		
	}
}
