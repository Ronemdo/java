package QLLuong;

import java.time.LocalDate;

public class NhanVienBienChe extends NhanVien{
	private double hsl;
	private LocalDate ngayVaoBC;

	public NhanVienBienChe(String maNhanVien, String hoTen, LocalDate ngaySinh, double hsl, LocalDate ngayVaoBC) {
		super(maNhanVien, hoTen, ngaySinh);
		this.hsl = hsl;
		this.ngayVaoBC = ngayVaoBC;
	}
	
	public int TinhSoNamCongTac() {
		return LocalDate.now().getYear() - ngayVaoBC.getYear();
	}
	
	public double TinhLuong() {
		double luongCoBan = hsl * 1490000;
		int soNamCongTac = TinhSoNamCongTac();
		double phuCap;
		
		if (soNamCongTac <= 10) {
			phuCap = 0.05 * luongCoBan;
		} else if (soNamCongTac > 10 && soNamCongTac <=20) {
			phuCap = 0.10 * luongCoBan;
		} else {
			phuCap = 0.15 * luongCoBan;
		}
		return luongCoBan + phuCap;
	}
	
	
	
	public double getHsl() {
		return hsl;
	}

	public void hienThi() {

	    }

}
