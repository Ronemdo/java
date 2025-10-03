package BT;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class KetNoiCSDL {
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
	
	public void HienThi() {
		try {
			String sql = "SELECT * FROM KhachHangInternet";
			PreparedStatement pr = cn.prepareStatement(sql);
			ResultSet rs = pr.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString(1)+","+rs.getString(2)+","+rs.getString(3)+","+rs.getString(4)+","+rs.getDate("NgayDK")+","+rs.getString(6));
			}
			rs.close();
			cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void ThemKhachHang(String line) {
		try  {
			String[] p = line.split(",");
			String sqlCheck = "SELECT COUNT(*) FROM KhachHangInternet WHERE MaKH = ?";
			PreparedStatement check = cn.prepareStatement(sqlCheck);
			check.setString(1, p[3]);
			ResultSet rs = check.executeQuery();
			rs.next();
			int dem = rs.getInt(1);
			if ( dem > 0) {
				System.out.println("Trùng mã khách hàng");
				return;
			}
				PreparedStatement chen = cn.prepareStatement("INSERT INTO KhachHangInternet VALUES (?, ?, ?, ?, ?, ?)");
				chen.setString(1, p[0]);//makh
				chen.setString(2, p[1]);//tenkh
				chen.setString(3, p[2]);//tendichvu
				chen.setString(4, p[3]);//madichvu
				chen.setString(5, p[4]);//ngaydk
				chen.setString(6, p[5]);//bang thong
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
