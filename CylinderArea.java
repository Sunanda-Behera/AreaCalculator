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

public class CylinderArea extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField height;
	private JTextField radius;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CylinderArea frame = new CylinderArea();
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
	public CylinderArea() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 615, 439);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Cylinder Area");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblNewLabel.setBounds(210, 32, 172, 31);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Height");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(27, 90, 101, 31);
		contentPane.add(lblNewLabel_1);
		
		height = new JTextField();
		height.setFont(new Font("Tahoma", Font.BOLD, 15));
		height.setBounds(138, 86, 109, 35);
		contentPane.add(height);
		height.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Enter Radius");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2.setBounds(301, 90, 101, 31);
		contentPane.add(lblNewLabel_2);
		
		radius = new JTextField();
		radius.setFont(new Font("Tahoma", Font.BOLD, 15));
		radius.setBounds(430, 86, 125, 35);
		contentPane.add(radius);
		radius.setColumns(10);
		
		JTextArea result = new JTextArea();
		result.setFont(new Font("Monospaced", Font.BOLD, 13));
		result.setBounds(93, 259, 401, 72);
		contentPane.add(result);
		
		JButton cylinderArea = new JButton("Cylinder Area");
		cylinderArea.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String sheight = height.getText();
				String sradius = radius.getText();
				Cylinder cylinder = new Cylinder(Integer.parseInt(sheight),Integer.parseInt(sradius));
				double area = cylinder.calculateArea();
				result.setText("Area of cylinder with height " +sheight+ " and radius " + sradius +" is " + area);
			}
		});
		cylinderArea.setFont(new Font("Tahoma", Font.BOLD, 15));
		cylinderArea.setBounds(212, 184, 149, 31);
		contentPane.add(cylinderArea);

	}
}
