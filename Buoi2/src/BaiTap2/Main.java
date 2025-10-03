package BaiTap2;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// tính tuổi từ ngày sinh(dd/MM/yyyy)
public class Main {
	
	static int TinhTuoi(String ns) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaysinh = LocalDate.parse(ns,dtf);
		LocalDate ngayhientai = LocalDate.now();
		Period different = Period.between(ngaysinh, ngayhientai);
		return different.getYears();
	}
	
	static String TinhTuoi2(String ns) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaysinh = LocalDate.parse(ns,dtf);
		LocalDate ngayhientai = LocalDate.now();
		Period different = Period.between(ngaysinh, ngayhientai);
		int y = different.getYears();
		int m = different.getMonths();
		int d = different.getDays();
		
		
		return String.valueOf(y) +  " nam " + String.valueOf(m) +  " thang " + String.valueOf(d) +  " ngay ";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String NgaySinh;
		System.out.print("Nhập ngày sinh (dd/MM/yyyy): ");
		NgaySinh = sc.nextLine();
		System.out.println("Tuổi của bạn là: " + TinhTuoi(NgaySinh));
		System.out.println("Tuổi của bạn chính xác theo ngày: " + TinhTuoi2(NgaySinh));

	}

}
