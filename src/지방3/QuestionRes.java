package 지방3;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Font;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetAdapter;
import java.awt.dnd.DropTargetDropEvent;

import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class QuestionRes extends BF {

	private JPanel contentPane;
	JLabel jl;
	JTextField jtf;
	JLabel jl_1;
	JTextField jtf_1;
	JLabel jl_2;
	JScrollPane jsp;
	JTextArea textArea;
	JButton jb;
	JButton jb_1;
	JLabel jl_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QuestionRes frame = new QuestionRes();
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
	public QuestionRes() {
		setTitle("\uC9C8\uBB38 \uB4F1\uB85D");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 666, 409);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		jl_3 = new JLabel("\uC9C8\uBB38 \uB0B4\uC6A9");
		jl_3.setBounds(322, 111, 65, 15);
		contentPane.add(jl_3);
		
		jl_2 = new JLabel("\uC81C\uBAA9");
		jl_2.setBounds(322, 67, 58, 15);
		contentPane.add(jl_2);
		
		jl = new JLabel("\uC9C8\uBB38 \uB4F1\uB85D");
		jl.setFont(new Font("맑은 고딕", Font.BOLD, 20));
		jl.setHorizontalAlignment(SwingConstants.CENTER);
		jl.setBounds(0, 0, 650, 57);
		contentPane.add(jl);
		
		jtf = new JTextField();
		jtf.setBounds(0, 339, 0, 0);
		contentPane.add(jtf);
		jtf.setColumns(10);
		
		jl_1 = new JLabel("");
		jl_1.setBorder(new LineBorder(new Color(0, 0, 0)));
		jl_1.setBounds(24, 67, 286, 272);
		contentPane.add(jl_1);
		
		jtf_1 = new JTextField();
		jtf_1.addKeyListener(new Jtf_1KeyListener());
		jtf_1.addFocusListener(new Jtf_1FocusListener());
		jtf_1.setOpaque(false);
		jtf_1.setBounds(322, 67, 316, 34);
		contentPane.add(jtf_1);
		jtf_1.setColumns(10);
		
		jsp = new JScrollPane();
		jsp.setOpaque(false);
		jsp.setBounds(322, 111, 316, 186);
		jsp.getViewport().setBackground(Color.white);
		jsp.getViewport().setOpaque(false);
		contentPane.add(jsp);
		
		textArea = new JTextArea();
		textArea.addKeyListener(new TextAreaKeyListener());
		textArea.addFocusListener(new TextAreaFocusListener());
		textArea.setOpaque(false);
		textArea.setLineWrap(true);
		jsp.setViewportView(textArea);
		
		jb = new JButton("\uC120\uC0DD\uB2D8\uC744 \uC120\uD0DD\uD574\uC8FC\uC138\uC694.");
		jb.addActionListener(new JbActionListener());
		jb.setBounds(321, 307, 168, 34);
		contentPane.add(jb);
		
		jb_1 = new JButton("\uC9C8\uBB38 \uB4F1\uB85D");
		jb_1.addActionListener(new Jb_1ActionListener());
		jb_1.setBounds(495, 307, 143, 32);
		contentPane.add(jb_1);
		
		setWhites(jb);
		setGreen(jb_1);
		new DropTarget(jl_1, new DropTargetAdapter() {
			
			@Override
			public void drop(DropTargetDropEvent dtde) {
				dtde.acceptDrop(DnDConstants.ACTION_COPY);
				var tf = dtde.getTransferable();
				try {
					File f = ((List<File>) tf.getTransferData(DataFlavor.javaFileListFlavor)).get(0);
					
					if(!f.getAbsolutePath().contains("\\question\\")) {
						throw new IOException();
					}
					type = f.getName().replace(".jpg", "");
					jl_1.setIcon(getIcon("question/"+type+".jpg", jl_1.getWidth(), jl_1.getHeight()));
				} catch (UnsupportedFlavorException | IOException e) {
					msgErr("question폴더에서 이미지를 선택해주세요.");
					jl_1.setIcon(null);
					type = null;
				}
			}
		});
	}

	String type;
	int tno;
	private class TextAreaFocusListener extends FocusAdapter {
		@Override
		public void focusGained(FocusEvent e) {
			jl_3.setVisible(false);
		}
		@Override
		public void focusLost(FocusEvent e) {
			if(textArea.getText().isBlank())
				jl_3.setVisible(true);
		}
	}
	private class Jtf_1FocusListener extends FocusAdapter {
		@Override
		public void focusGained(FocusEvent e) {
			jl_2.setVisible(false);
		}
		@Override
		public void focusLost(FocusEvent e) {
			if(jtf_1.getText().isBlank())
				jl_2.setVisible(true);
		}
	}
	private class TextAreaKeyListener extends KeyAdapter {
		@Override
		public void keyTyped(KeyEvent e) {
			SwingUtilities.invokeLater(new Runnable() {
				@Override
				public void run() {
					var txt = textArea.getText();
					if(txt.length()>500)
						textArea.setText(txt.substring(0,500));
				}
			});
		}
	}
	private class Jtf_1KeyListener extends KeyAdapter {
		@Override
		public void keyTyped(KeyEvent e) {
			SwingUtilities.invokeLater(new Runnable() {
				@Override
				public void run() {
					var txt = jtf_1.getText();
					if(txt.length()>30)
						jtf_1.setText(txt.substring(0,30));
				}
			});
		}
	}
	private class JbActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var t = new TeacherList();
			t.addWindowListener(new WindowAdapter() {
				@Override
				public void windowClosed(WindowEvent e) {
					if(t.name!=null) {
						jb.setText(t.name+" 선생님");
						tno = t.no;
					}
				}
			});
			showPage(t);
		}
	}
	private class Jb_1ActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			var txt = jtf_1.getText();
			var txt2 = textArea.getText();
			if(tno == 0) {
				if(msgCon("선생님을 선택하지 않았습니다. 선생님 폼으로 이동하시겠습니까?")==JOptionPane.YES_OPTION) {
					var t = new TeacherList();
					t.addWindowListener(new WindowAdapter() {
						@Override
						public void windowClosed(WindowEvent e) {
							if(t.name!=null) {
								jb.setText(t.name+" 선생님");
								tno = t.no;
							}
						}
					});
					showPage(t);
				}
				return;
			}
			if(txt.isBlank()||txt2.isBlank()) {
				msgErr("내용을 입력해 주세요.");
				return;
			}
			if(type == null) {
				msgErr("사진을 선택해주세요.");
				return;
			}
			if(txt.matches(".*(시발|씨발|썅|병신|또라이|개새끼|존나)+.*")||txt2.matches(".*(시발|씨발|썅|병신|또라이|개새끼|존나)+.*")) {
				msgErr("비속어는 사용하실 수 없습니다.");
				return;
			}
			
			try (var pre = pre("insert into catalog values(0, ?, ?, ?, ?, ?, ?, null)")) {
				preSet(pre, uno, tno, type, txt, LocalDate.now(), txt2);
				pre.execute();
				msgInfo("질문이 등록되었습니다.");
				dispose();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}
}
