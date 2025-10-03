package BaiThucHanh;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class KetNoiCSDL {
	public static Connection cn;
	public void KetNoi() {    //hàm kết nối cơ sỡ dữ liệu
		try {
			//đầu tiên nạp driver
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			System.out.println("nạp driver thành công");
			String url = "jdbc:sqlserver://DESKTOP-4PMS7SS:1433;databaseName=QLThietBi;trustServerCertificate=true";
			String user = "sa";
			String pass = "123";
			cn = DriverManager.getConnection(url,user,pass);
			System.out.println("Kết nối CSDL thành công");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void HienThi() { // hàm hiển thị cơ sỡ dữ liệu
		try {
			String sql = "SELECT * FROM ThietBi";
			PreparedStatement pr = cn.prepareStatement(sql);
			ResultSet rs = pr.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString(1)+","+rs.getString(2)+","+rs.getString(3)+","+rs.getDate("NgaySanXuat")+","+rs.getString(5));
			}
			rs.close();
			cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
