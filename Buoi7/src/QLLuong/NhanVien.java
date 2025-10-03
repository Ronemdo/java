package QLLuong;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class NhanVien {
	protected String maNhanVien;
	protected String hoTen;
	protected LocalDate ngaySinh;
	protected static final DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	
	public NhanVien(String maNhanVien, String hoTen, LocalDate ngaySinh) {
		super();
		this.maNhanVien = maNhanVien;
		this.hoTen = hoTen;
		this.ngaySinh = ngaySinh;
	}
	
	
	 public int TinhTuoi() {
	        return LocalDate.now().getYear() - ngaySinh.getYear();
	    }
	
	public abstract double TinhLuong();
	
	public abstract void hienThi();
	


	
	
	
	

}
