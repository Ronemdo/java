package KT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Connect {
public static Connection cn;
public static void KetNoi() {
	try {
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		System.out.println("Nap Driver OK");
		String url = "jdbc:sqlserver://DESKTOP-4PMS7SS:1433;databaseName=DIEMTUYENSINH;trustServerCertificate=true";
		String user = "sa";
		String pass = "123";
		cn = DriverManager.getConnection(url,user,pass);
		System.out.println("Ket noi CSDL OK");
	} catch (Exception e) {
		e.printStackTrace();
	}
}
public void HienThi() {
	try {
		String sql = "SELECT * FROM SINHVIEN";
		PreparedStatement pr = cn.prepareStatement(sql);
		ResultSet rs = pr.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getString(1)+","+rs.getString(2)+","+rs.getString(3)+","+rs.getString(4));
		}
	} catch (Exception e) {
		
	}
}
}
