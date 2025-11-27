package Colors;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JColorChooser;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Colors {

	private JFrame frame;

	// trenutno aktivne boje
	private Color borderColor = Color.BLACK;
	private Color innerColor = Color.WHITE;

	// panel (može ostati prazan)
	private JPanel previewPanel;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Colors window = new Colors();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Colors() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 500, 350);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		//-------------------------------------
		// PANEL (prazan – samo postoji)
		//-------------------------------------
		previewPanel = new JPanel();
		previewPanel.setBounds(50, 20, 350, 150);
		frame.getContentPane().add(previewPanel);

		//-------------------------------------
		// BORDER COLOR BUTTON
		//-------------------------------------
		JButton btnBorder = new JButton("Border button");
		btnBorder.setBounds(50, 200, 120, 30);
		btnBorder.setBackground(borderColor);
		frame.getContentPane().add(btnBorder);

		btnBorder.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose Border Color", borderColor);
				if (chosen != null) {
					borderColor = chosen;
					btnBorder.setBackground(borderColor);  // prikazuje trenutno aktivnu boju
				}
			}
		});

		//-------------------------------------
		// INNER COLOR BUTTON
		//-------------------------------------
		JButton btnInner = new JButton("Inner button");
		btnInner.setBounds(200, 200, 120, 30);
		btnInner.setBackground(innerColor);
		frame.getContentPane().add(btnInner);

		btnInner.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color chosen = JColorChooser.showDialog(null, "Choose Inner Color", innerColor);
				if (chosen != null) {
					innerColor = chosen;
					btnInner.setBackground(innerColor);  // prikazuje trenutno aktivnu boju
				}
			}
		});
	}
}
