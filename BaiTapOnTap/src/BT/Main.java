package BT;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) throws IOException {
		//đọc dữ liệu trong file
		String url = "D://Nam_Nhom13//khachhang.txt";
		try (BufferedReader br = new BufferedReader(new FileReader(url))){
			String line;
			while((line = br.readLine()) != null ) {
				System.out.println(line);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		//tao arraylist
		ArrayList<String> danhsachkhachhang = new ArrayList<String>();
		BufferedReader br = new BufferedReader(new FileReader("D://Nam_Nhom13//khachhang.txt"));
		String line;
		while((line = br.readLine()) !=null ) {
			danhsachkhachhang.add(line);
		}
		br.close();
		
		
		//tao arraylist khachkhachinternet
		ArrayList<String> khachhanginternet = new ArrayList<String>();
		//tao arraylist khachkhachdienthoai
		ArrayList<String> khachhangdienthoai = new ArrayList<String>();
		
		for(String kh:danhsachkhachhang) {
			if(kh.startsWith("IN")) 
			{
				khachhanginternet.add(kh);
			}
			else if(kh.startsWith("DT"))
			{
				khachhangdienthoai.add(kh);
			}
		}
		System.out.println("\n");
		System.out.println("Danh sách khách hàng internet: ");
		for(String kh:khachhanginternet) {
			System.out.println(kh);
		}
		System.out.println("\n");
		System.out.println("Danh sách khách hàng điện thoại: ");
		for(String kh:khachhangdienthoai) {
			System.out.println(kh);
		}
		System.out.println("\n");
		KetNoiCSDL kn = new KetNoiCSDL();
		kn.KetNoi();
		
		for(String kh:khachhanginternet) {
			kn.ThemKhachHang(kh);
		}
		kn.HienThi();
	}

}
