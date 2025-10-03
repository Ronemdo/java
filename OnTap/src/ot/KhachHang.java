package ot;

public class KhachHang {
	protected String maDV;
	protected String tenDV;
	protected String tenKH;
	protected String maKH;
	protected String ngayDK;
	public KhachHang(String maDV, String tenDV, String tenKH, String maKH, String ngayDK) {
		super();
		this.maDV = maDV;
		this.tenDV = tenDV;
		this.tenKH = tenKH;
		this.maKH = maKH;
		this.ngayDK = ngayDK;
	}
	public String getMaDV() {
		return maDV;
	}
	public void setMaDV(String maDV) {
		this.maDV = maDV;
	}
	public String getTenDV() {
		return tenDV;
	}
	public void setTenDV(String tenDV) {
		this.tenDV = tenDV;
	}
	public String getTenKH() {
		return tenKH;
	}
	public void setTenKH(String tenKH) {
		this.tenKH = tenKH;
	}
	public String getMaKH() {
		return maKH;
	}
	public void setMaKH(String maKH) {
		this.maKH = maKH;
	}
	public String getNgayDK() {
		return ngayDK;
	}
	public void setNgayDK(String ngayDK) {
		this.ngayDK = ngayDK;
	}
	
	public void HienThi() {
		 
	}
}
