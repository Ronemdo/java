package LTGD;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JTextField;

public class BaiTap extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tf_a;
	private JTextField tf_b;
	private JTextField tf_tong;
	private JTextField tf_hieu;
	private JTextField tf_tich;
	private JTextField tf_thuong;

	
	double a,b,tong,hieu,tich,thuong;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BaiTap frame = new BaiTap();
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
	public BaiTap() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 410);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Các phép tính cơ bản");
		lblNewLabel.setBounds(114, 23, 209, 58);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("b = ");
		lblNewLabel_1.setBounds(81, 146, 45, 13);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("a =");
		lblNewLabel_2.setBounds(81, 111, 45, 13);
		contentPane.add(lblNewLabel_2);
		
		JButton btn_tong = new JButton("Tổng");
		btn_tong.setBounds(47, 183, 85, 21);
		contentPane.add(btn_tong);
		
		JButton btn_hieu = new JButton("Hiệu");
		btn_hieu.setBounds(47, 214, 85, 21);
		contentPane.add(btn_hieu);
		
		JButton btn_tich = new JButton("Tích");
		btn_tich.setBounds(47, 245, 85, 21);
		contentPane.add(btn_tich);
		
		JButton btn_thuong = new JButton("Thương");
		btn_thuong.setBounds(47, 276, 85, 21);
		contentPane.add(btn_thuong);
		
		tf_a = new JTextField();
		tf_a.setBounds(238, 108, 96, 19);
		contentPane.add(tf_a);
		tf_a.setColumns(10);
		
		tf_b = new JTextField();
		tf_b.setBounds(238, 143, 96, 19);
		contentPane.add(tf_b);
		tf_b.setColumns(10);
		
		tf_tong = new JTextField();
		tf_tong.setBounds(238, 184, 96, 19);
		contentPane.add(tf_tong);
		tf_tong.setColumns(10);
		
		tf_hieu = new JTextField();
		tf_hieu.setBounds(238, 215, 96, 19);
		contentPane.add(tf_hieu);
		tf_hieu.setColumns(10);
		
		tf_tich = new JTextField();
		tf_tich.setBounds(238, 246, 96, 19);
		contentPane.add(tf_tich);
		tf_tich.setColumns(10);
		
		tf_thuong = new JTextField();
		tf_thuong.setBounds(238, 277, 96, 19);
		contentPane.add(tf_thuong);
		tf_thuong.setColumns(10);
		
		
		
		btn_tong.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				a = Double.parseDouble(tf_a.getText());
				b = Double.parseDouble(tf_b.getText());
				tong = a + b;
				tf_tong.setText(String.valueOf(tong));
				
			}
		});
		
		
		btn_hieu.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				a = Double.parseDouble(tf_a.getText());
				b = Double.parseDouble(tf_b.getText());
				hieu = a - b;
				tf_hieu.setText(String.valueOf(hieu));
				
			}
		});
		
		
		
		btn_tich.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				a = Double.parseDouble(tf_a.getText());
				b = Double.parseDouble(tf_b.getText());
				tong = a * b;
				tf_tich.setText(String.valueOf(tich));
				
			}
		});
	
		btn_thuong.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					double a = Double.parseDouble(tf_a.getText());
					double b = Double.parseDouble(tf_b.getText());
					if (b == 0) {
						tf_thuong.setText("Không chia được");
					} else {
						double thuong = a / b;
						tf_thuong.setText(String.valueOf(thuong));
					}
				} catch (NumberFormatException ex) {
					tf_thuong.setText("Lỗi!");
				}
			}
		});
	}
}