package ot;

public class KhachHangDienThoai extends KhachHang{
	private String loaiSIM;

	public KhachHangDienThoai(String maDV, String tenDV, String tenKH, String maKH, String ngayDK, String loaiSIM) {
		super(maDV, tenDV, tenKH, maKH, ngayDK);
		this.loaiSIM = loaiSIM;
	}

	public String getLoaiSIM() {
		return loaiSIM;
	}

	public void setLoaiSIM(String loaiSIM) {
		this.loaiSIM = loaiSIM;
	}
	public void HienThi() {
		System.out.println(maDV + "," + tenDV + "," + tenKH + "," + maKH+ "," + ngayDK +","+loaiSIM);
	}
}
