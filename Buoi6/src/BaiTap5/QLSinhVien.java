package BaiTap5;

public class QLSinhVien {

	public static void main(String[] args) {
		SinhVien sv1 = new SinhVien("ABC", "Nguyen Nhat Nam", 10);
		SinhVien sv2 = new SinhVien();
		sv2.setMaSV("DEF");
		sv2.setHoVaTen("Nguyen Nhat Bim");
		sv2.setDiemTB(9.5);
		
		System.out.println(sv1.display());
		System.out.println(sv2.display());

	}

}
