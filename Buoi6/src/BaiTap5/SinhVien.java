package BaiTap5;

public class SinhVien {
	private String maSV;
	private String hoVaTen;
	private double diemTB;
	
	
	public SinhVien(String maSV, String hoVaTen, double diemTB) {
		super();
		this.maSV = maSV;
		this.hoVaTen = hoVaTen;
		this.diemTB = diemTB;
	}
	public SinhVien() {
		super();
		this.maSV = "";
		this.hoVaTen = "";
		this.diemTB = 0;
	}
	
	
	
	public String getMaSV() {
		return maSV;
	}
	public void setMaSV(String maSV) {
		this.maSV = maSV;
	}
	public String getHoVaTen() {
		return hoVaTen;
	}
	public void setHoVaTen(String hoVaTen) {
		this.hoVaTen = hoVaTen;
	}
	public double getDiemTB() {
		return diemTB;
	}
	public void setDiemTB(double diemTB) {
		this.diemTB = diemTB;
	}
	
	
	public String display() {
		return this.maSV + " " + this.hoVaTen + " " + String.valueOf(this.diemTB);
	}
}
