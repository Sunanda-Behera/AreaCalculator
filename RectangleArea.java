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

public class RectangleArea extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField length;
	private JTextField width;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RectangleArea frame = new RectangleArea();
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
	public RectangleArea() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 557, 370);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel(" Rectangle Area ");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel.setBounds(151, 31, 227, 40);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Length");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(40, 112, 105, 22);
		contentPane.add(lblNewLabel_1);
		
		length = new JTextField();
		length.setFont(new Font("Tahoma", Font.BOLD, 15));
		length.setBounds(157, 112, 105, 31);
		contentPane.add(length);
		length.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Enter Width");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2.setBounds(291, 112, 99, 22);
		contentPane.add(lblNewLabel_2);
		
		width = new JTextField();
		width.setFont(new Font("Tahoma", Font.BOLD, 15));
		width.setBounds(400, 110, 106, 31);
		contentPane.add(width);
		width.setColumns(10);
		
		JTextArea result = new JTextArea();
		result.setLineWrap(true);
		result.setFont(new Font("Monospaced", Font.BOLD, 13));
		result.setBounds(40, 216, 466, 69);
		contentPane.add(result);
		
		JButton rectangleArea = new JButton("Calculate Area");
		rectangleArea.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String slength = length.getText();
				String swidth = width.getText();
				Rectangle rectangle = new Rectangle(Integer.parseInt(slength),Integer.parseInt(swidth));
				int area = rectangle.calculateArea();
				result.setText("Area of Rectangle with length " +slength+ " and width " + swidth +" is " + area);
			}
		});
		rectangleArea.setFont(new Font("Tahoma", Font.BOLD, 14));
		rectangleArea.setBounds(216, 161, 145, 31);
		contentPane.add(rectangleArea);

	}

}
