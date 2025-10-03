package QLLuong;

import java.time.LocalDate;

public class NhanVienHopDong extends NhanVien{
	private int soNgayCong;
	
	
	public NhanVienHopDong(String maNhanVien, String hoTen, LocalDate ngaySinh, int soNgayCong) {
		super(maNhanVien, hoTen, ngaySinh);
		this.soNgayCong = soNgayCong;
	}
	
	public double TinhLuong() {
		if (soNgayCong > 22) {
			return (22*500000) + ((soNgayCong-22)*500000 * 1.5);
		}
		return soNgayCong * 500000;
	}
	 public void hienThi() {

	    }
}
