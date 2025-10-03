package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class KetNoi {
	public static Connection cn;
	public void KetNoiCSDL() {
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");// nap driver
			System.out.println("Nap Driver thanh cong");
			String url = "jdbc:sqlserver://DESKTOP-4PMS7SS:1433;databaseName=DIEMTUYENSINH;trustServerCertificate=true";
			String user = "sa";
			String pass = "123";
			cn = DriverManager.getConnection(url,user,pass);
			System.out.println("Ket noi CSDL thanh cong ");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
	public void HienThi() {
		try {
			String Sql = "select * from SINHVIEN";
			PreparedStatement pr  = cn.prepareStatement(Sql);
			ResultSet rs = pr.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getString(1)+rs.getString(2)+rs.getDate("NgaySinh"));
			}
			rs.close();
			cn.close();
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
}
