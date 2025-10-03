package BT1;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
	
	static String TinhTuoi(String ns) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaysinh = LocalDate.parse(ns,dtf);
		LocalDate ngayhientai = LocalDate.now();
		Period diff = Period.between(ngaysinh, ngayhientai);
		int y = diff.getYears();
		int m = diff.getMonths();
		int d = diff.getDays();

		return String.valueOf(y) + " năm " + String.valueOf(m) + " tháng " + String.valueOf(d) + " ngày ";
	}
	
	static String TinhTuoiDL(String ns, String ndl) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaysinh = LocalDate.parse(ns,dtf);
		LocalDate ngaydilam = LocalDate.parse(ndl,dtf);
		Period diff = Period.between(ngaysinh, ngaydilam);
		int y = diff.getYears();
		int m = diff.getMonths();
		int d = diff.getDays();

		return String.valueOf(y) + " năm " + String.valueOf(m) + " tháng " + String.valueOf(d) + " ngày";
	}

	static LocalDate TuoiNghiHuu(String ns, String gt) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaysinh = LocalDate.parse(ns,dtf);
		int tnh = gt.equalsIgnoreCase("Nam") ? 60 : 50;
		return ngaysinh.plusYears(tnh);	
	}
	
	static double TinhHSL(String ndl, LocalDate nnh) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaydilam = LocalDate.parse(ndl,dtf);
		int namlamviec = (int) ChronoUnit.YEARS.between(ngaydilam, nnh);
		return 2.34 + (namlamviec/3)*0.33;
	}
	
	static double TinhLuong(double l) {
		return l * 1800000;	
	}
	
	static double TinhPhuCap(double l,int nlv) {
		int TroCap = Math.max(nlv - 5, 0);
		return (5 + TroCap) * l/100;
	}
	static double TinhLuongHuu(double lh) {
		return 0.7*lh;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String NgaySinh, Ten, GioiTinh, NgayBDDL;
		
		System.out.print("Họ tên: ");
		Ten = sc.nextLine();
		
		System.out.println("Nhập ngày sinh (dd/MM/yyyy): ");
		NgaySinh = sc.nextLine();
		
		System.out.println("Nhập giới tính (Nam/Nữ): ");
		GioiTinh = sc.nextLine();
		
		LocalDate ns = LocalDate.parse(NgaySinh, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		LocalDate minnlv = ns.plusYears(18);
		LocalDate nlv;
		
		while(true) {
			System.out.println("Nhập ngày bắt đầu đi làm (dd/MM/yyyy): ");
			NgayBDDL = sc.nextLine();
			nlv = LocalDate.parse(NgayBDDL, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			if(!nlv.isBefore(minnlv)) {
				break;
			}
			System.out.println("Ngày bắt đầu làm việc phải cách ngày sinh tối thiểu 18 năm. ");
		}
		LocalDate NgayNghiHuu = TuoiNghiHuu(NgaySinh, GioiTinh);
		double HSL = TinhHSL(nlv.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), NgayNghiHuu);
		double luong = TinhLuong(HSL);
		int NamLamViec = (int) ChronoUnit.YEARS.between(nlv, NgayNghiHuu);
		double PhuCap = TinhPhuCap(luong, NamLamViec);
		double LuongCuoiCung = 	luong + PhuCap;
		double LuongHuu = TinhLuongHuu(LuongCuoiCung);
		
		System.out.println("Thông tin nhân viên");
		System.out.println("Họ tên "+ Ten);
		System.out.println("Tuổi hiện tại: "+ TinhTuoi(NgaySinh));
		System.out.println("Tuổi khi bắt đầu đi làm: " + TinhTuoiDL(NgaySinh,nlv.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
		System.out.println("Ngày nghỉ hưu: " +NgayNghiHuu.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
		System.out.println("Hệ số lương lúc về hưu: "+HSL);
		System.out.println("Lương tháng cuối cùng: "+ (int) LuongCuoiCung);
		System.out.println("Lương hưu: "+ (int)LuongHuu);
		
	}

}
