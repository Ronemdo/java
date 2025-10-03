package BT;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;

public class GiaoDienKHInternet {

	private JFrame frame;
	private JTable table;
	private JTextField txtNhapN;
	private DefaultTableModel model;
	private KetNoiCSDL db = new KetNoiCSDL();

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				GiaoDienKHInternet window = new GiaoDienKHInternet();
				window.frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public GiaoDienKHInternet() {
		initialize();
		db.KetNoi();
	}

	private void initialize() {
		frame = new JFrame("Hiển thị KH Internet lâu nhất");
		frame.setBounds(100, 100, 700, 400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNhapN = new JLabel("Nhập số lượng khách hàng:");
		lblNhapN.setBounds(20, 20, 200, 20);
		frame.getContentPane().add(lblNhapN);

		txtNhapN = new JTextField();
		txtNhapN.setBounds(220, 20, 100, 25);
		frame.getContentPane().add(txtNhapN);
		txtNhapN.setColumns(10);

		JButton btnHienThi = new JButton("Hiển thị");
		btnHienThi.setBounds(340, 20, 100, 25);
		frame.getContentPane().add(btnHienThi);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 70, 640, 270);
		frame.getContentPane().add(scrollPane);

		table = new JTable();
		model = new DefaultTableModel(
			new Object[][] {},
			new String[] { "MaDV", "TenDV", "TenKH", "MaKH", "NgayDK", "BangThong" }
		);
		table.setModel(model);
		scrollPane.setViewportView(table);

		// Xử lý nút hiển thị
		btnHienThi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int n = Integer.parseInt(txtNhapN.getText());
					hienThiKHInternetLauNhat(n);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(frame, "Vui lòng nhập số nguyên hợp lệ!");
				}
			}
		});
	}

	// Hàm truy vấn n khách hàng sử dụng lâu nhất
	private void hienThiKHInternetLauNhat(int n) {
		try {
			model.setRowCount(0); // clear bảng

			String sql = 
				"""
				WITH XepHang AS (
					SELECT *, RANK() OVER (ORDER BY NgayDK ASC) AS Hang
					FROM KhachHangInternet
				)
				SELECT * FROM XepHang WHERE Hang <= ?
				""";

			PreparedStatement ps = KetNoiCSDL.cn.prepareStatement(sql);
			ps.setInt(1, n);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				model.addRow(new Object[] {
					rs.getString("MaDV"),
					rs.getString("TenDV"),
					rs.getString("TenKH"),
					rs.getString("MaKH"),
					rs.getDate("NgayDK"),
					rs.getString("BangThong")
				});
			}

			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(frame, "Lỗi truy vấn: " + e.getMessage());
		}
	}
}
