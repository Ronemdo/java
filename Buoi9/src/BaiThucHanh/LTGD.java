package BaiThucHanh;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;
import java.sql.*;

public class LTGD extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tf_otim;
	private JTextArea ta_hienthi;
	private static Connection cn;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				LTGD frame = new LTGD();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public LTGD() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Nhập mã thiết bị hoặc tên thiết bị:");
		lblNewLabel.setBounds(21, 270, 250, 13);
		contentPane.add(lblNewLabel);

		tf_otim = new JTextField();
		tf_otim.setBounds(280, 266, 200, 21);
		contentPane.add(tf_otim);
		tf_otim.setColumns(10);

		JButton btn_timkiem = new JButton("Tìm kiếm");
		btn_timkiem.addActionListener(e -> {
			KetNoi();
			TimKiem();
		});
		btn_timkiem.setBounds(500, 265, 100, 23);
		contentPane.add(btn_timkiem);

		ta_hienthi = new JTextArea();
		ta_hienthi.setEditable(false);
		JScrollPane scrollPane = new JScrollPane(ta_hienthi);
		scrollPane.setBounds(21, 20, 580, 220);
		contentPane.add(scrollPane);
	}

	public void KetNoi() {
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			String url = "jdbc:sqlserver://DESKTOP-4PMS7SS:1433;databaseName=QLThietBi;trustServerCertificate=true";
			String user = "sa";
			String pass = "123";
			cn = DriverManager.getConnection(url, user, pass);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Lỗi kết nối CSDL!");
			e.printStackTrace();
		}
	}

	public void TimKiem() {
		try {
			String tukhoa = tf_otim.getText().trim();
			String sql = "SELECT * FROM ThietBi WHERE MaTB LIKE ? OR TenTB LIKE ?";
			PreparedStatement pr = cn.prepareStatement(sql);
			pr.setString(1, "%" + tukhoa + "%");
			pr.setString(2, "%" + tukhoa + "%");

			ResultSet rs = pr.executeQuery();

			StringBuilder sb = new StringBuilder();
			while (rs.next()) {
				String ma = rs.getString("MaTB");
				String ten = rs.getString("TenTB");
				Date ngay = rs.getDate("NgaySanXuat");
				
				sb.append(ma).append(" | ").append(ten).append(" | ").append(ngay).append(" | ");
			}

			if (sb.length() == 0) {
				ta_hienthi.setText("Không tìm thấy thiết bị nào.");
			} else {
				ta_hienthi.setText(sb.toString());
			}

			rs.close();
			pr.close();
			cn.close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Lỗi truy vấn dữ liệu!");
			e.printStackTrace();
		}
	}
}
