import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SquareArea extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField length;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SquareArea frame = new SquareArea();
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
	public SquareArea() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 568, 401);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("SQUARE AREA");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel.setBounds(176, 35, 187, 32);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Length");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(98, 105, 109, 37);
		contentPane.add(lblNewLabel_1);
		
		length = new JTextField();
		length.setFont(new Font("Tahoma", Font.BOLD, 15));
		length.setBounds(262, 107, 156, 37);
		contentPane.add(length);
		length.setColumns(10);
		
		JTextArea result = new JTextArea();
		result.setFont(new Font("Monospaced", Font.BOLD, 15));
		result.setBounds(98, 234, 374, 97);
		contentPane.add(result);
		
		JButton square = new JButton("Calculate Area");
		square.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String slength = length.getText();
				Square square = new Square(Integer.parseInt(slength));
				int area = square.calculateArea();
				result.setText("Area of Square with length " +slength+ " is " + area);
			}
		});
		square.setFont(new Font("Tahoma", Font.BOLD, 13));
		square.setBounds(198, 177, 143, 23);
		contentPane.add(square);

	}
}
