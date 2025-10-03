package BaiTap6;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class SinhVien {
	private String hoTen;
	private String ngaySinh;
	private double diemTB;
	
	
	public SinhVien() {
		super();
		this.hoTen = "";
		this.ngaySinh = "";
		this.diemTB = 0;
	}
	
	public SinhVien(String hoTen, String ngaySinh, double diemTB) {
		super();
		this.hoTen = hoTen;
		this.ngaySinh = ngaySinh;
		this.diemTB = diemTB;
	}
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public String getNgaySinh() {
		return ngaySinh;
	}
	public void setNgaySinh(String ngaySinh) {
		this.ngaySinh = ngaySinh;
	}
	public double getDiemTB() {
		return diemTB;
	}
	public void setDiemTB(double diemTB) {
		this.diemTB = diemTB;
	}
	
	static int TinhTuoi(String ns) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate ngaysinh = LocalDate.parse(ns,dtf);
		LocalDate ngayhientai = LocalDate.now();
		Period different = Period.between(ngaysinh, ngayhientai);
		return different.getYears();		
	}
	
	  public String getDiemChu() {
	        if (diemTB >= 8.5) return "A";
	        else if (diemTB >= 7.0) return "B";
	        else if (diemTB >= 5.5) return "C";
	        else if (diemTB >= 4.0) return "D";
	        else return "F";
	    }
	    
	    public String getXepLoai() {
	        switch (getDiemChu()) {
	            case "A": return "Giỏi";
	            case "B": return "Khá";
	            case "C": return "Trung bình";
	            case "D": return "Trung bình yếu";
	            default: return "Yếu";
	        }
	    }
	    
	    public void hienThi() {
	        System.out.printf("%-20s %-12s %-6s %-6.1f %-3s %-15s\n", hoTen, ngaySinh, TinhTuoi(ngaySinh),diemTB, getDiemChu(), getXepLoai());
	    }
	    
	    public String toFileString() {
	        return hoTen + "," + ngaySinh + "," + TinhTuoi(ngaySinh) +","+ diemTB + "," + getDiemChu() + "," + getXepLoai();
	    }
	
}
