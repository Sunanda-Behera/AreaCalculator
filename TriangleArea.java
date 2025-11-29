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

public class TriangleArea extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField height;
	private JTextField base;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TriangleArea frame = new TriangleArea();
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
	public TriangleArea() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 545, 417);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Triangle Area");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel.setBounds(176, 24, 179, 37);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Height");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(21, 92, 110, 30);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Enter Base");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2.setBounds(301, 93, 100, 29);
		contentPane.add(lblNewLabel_2);
		
		height = new JTextField();
		height.setFont(new Font("Tahoma", Font.BOLD, 15));
		height.setBounds(128, 86, 130, 44);
		contentPane.add(height);
		height.setColumns(10);
		
		base = new JTextField();
		base.setFont(new Font("Tahoma", Font.BOLD, 15));
		base.setBounds(396, 87, 127, 44);
		contentPane.add(base);
		base.setColumns(10);
		
		JTextArea result = new JTextArea();
		result.setFont(new Font("Monospaced", Font.BOLD, 13));
		result.setBounds(62, 240, 404, 83);
		contentPane.add(result);
		
		JButton triangleArea = new JButton("Calculate Area");
		triangleArea.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sheight = height.getText();
				String sbase = base.getText();
				Triangle triangle = new Triangle(Integer.parseInt(sheight),Integer.parseInt(sbase));
				double area = triangle.calculateArea();
				result.setText("Area of triangle with height " +sheight+ " and base " + sbase +" is " + area);
			}
		});
		triangleArea.setFont(new Font("Tahoma", Font.BOLD, 13));
		triangleArea.setBounds(190, 176, 145, 23);
		contentPane.add(triangleArea);

	}
}
