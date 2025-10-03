package ot;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) throws IOException {
		
		ArrayList<KhachHangInternet> listInternet = new ArrayList<KhachHangInternet>();
		ArrayList<KhachHangDienThoai> listDienthoai = new ArrayList<KhachHangDienThoai>();
		
		try (BufferedReader br = new BufferedReader(new FileReader("D://Nam_Nhom13//khachhang.txt"))){
			String line;
			while((line = br.readLine()) != null) {
				String[] a = line.split(",");
				if(a[0].equals("IN")) {
					listInternet.add(new KhachHangInternet(a[0], a[1], a[2], a[3], a[4], a[5]));
				}else if(a[0].equals("DT")){
					listDienthoai.add(new KhachHangDienThoai(a[0], a[1], a[2], a[3], a[4], a[5]));	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Danh sách khách hàng internet: ");
		for(KhachHangInternet kh: listInternet) 
			kh.HienThi();
		System.out.println("Danh sách khách hàng điện thoại: ");
		for(KhachHangDienThoai kh: listDienthoai) 
			kh.HienThi();
		System.out.println("\n");
		
		Connect kn = new Connect();
		kn.KetNoi();
		kn.ThemKhachHangInternet();
		kn.HienThiKhachHangInternet();
	}

}
