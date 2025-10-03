package ot;

public class KhachHangInternet extends KhachHang{
	private String bangThong;

	public KhachHangInternet(String maDV, String tenDV, String tenKH, String maKH, String ngayDK, String bangThong) {
		super(maDV, tenDV, tenKH, maKH, ngayDK);
		this.bangThong = bangThong;
	}

	public String getBangThong() {
		return bangThong;
	}

	public void setBangThong(String bangThong) {
		this.bangThong = bangThong;
	}
	
	public void HienThi() {
		System.out.println(maDV + "," + tenDV + "," + tenKH + "," + maKH+ "," + ngayDK +","+bangThong);
	}
}
