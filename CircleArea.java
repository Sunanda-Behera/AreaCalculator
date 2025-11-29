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

public class CircleArea extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField radius;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CircleArea frame = new CircleArea();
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
	public CircleArea() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 543, 370);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Circle Area");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel.setBounds(175, 28, 164, 31);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Radius");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(67, 113, 111, 19);
		contentPane.add(lblNewLabel_1);
		
		radius = new JTextField();
		radius.setFont(new Font("Tahoma", Font.BOLD, 15));
		radius.setBounds(227, 100, 164, 45);
		contentPane.add(radius);
		radius.setColumns(10);
		
		JTextArea result = new JTextArea();
		result.setFont(new Font("Monospaced", Font.PLAIN, 13));
		result.setBounds(67, 231, 402, 67);
		contentPane.add(result);
		
		JButton circleArea = new JButton("Calculate Area");
		circleArea.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sradius = radius.getText();
				Circle circle = new Circle(Integer.parseInt(sradius));
				double area = circle.calculateArea();
				result.setText("Area of Circle with radius " +sradius+ " is " + area);
			}
		});
		circleArea.setFont(new Font("Tahoma", Font.BOLD, 15));
		circleArea.setBounds(175, 185, 149, 23);
		contentPane.add(circleArea);

	}

}
