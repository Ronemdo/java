package BaiLam;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Connect {
public static Connection cn;
	public void KetNoi() {
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			String url = "jdbc:sqlserver://DESKTOP-4PMS7SS:1433;databaseName=QLKhachHang;trustServerCertificate=true";
			String user = "sa";
			String pass = "123";
			cn = DriverManager.getConnection(url,user,pass);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void ThemKhachHangInternet() {
		try (BufferedReader br = new BufferedReader(new FileReader("D://Nam_Nhom13//khachhang.txt"))){
			String line;
			while(  (line=br.readLine()) !=null ) {
				
				String[] a = line.split(","); 
				if(a[0].equals("IN")) {
					String maKH = a[3];
					String sql = "SELECT COUNT(*) FROM KhachHangInternet WHERE maKH = ?";
					PreparedStatement check = cn.prepareStatement(sql);
					check.setString(1, maKH);
					ResultSet rs = check.executeQuery();
					rs.next();
					if(rs.getInt(1)==0) {
						String sql1 = "INSERT INTO KhachHangInternet VALUES (?,?,?,?,?,?)";
						PreparedStatement chen = cn.prepareStatement(sql1);
						chen.setNString(1, a[0]);
						chen.setNString(2, a[1]);
						chen.setNString(3, a[2]);
						chen.setNString(4, a[3]);
						chen.setNString(5, a[4]);
						chen.setNString(6, a[5]);
						chen.executeUpdate();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void HienThiKhachHangInternet() {
		try {
			String sql = "SELECT * FROM KhachHangInternet";
			PreparedStatement in = cn.prepareStatement(sql);
			ResultSet rs = in.executeQuery();
			System.out.println("Danh sách khách hàng internet trong CSDL");
			while (rs.next()) {
				System.out.println(rs.getString(1)+","+rs.getString(2)+","+rs.getString(3)+","+rs.getString(4)+","+rs.getDate("NgayDK")+","+rs.getString(6));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
