package BT1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Nhap ho va ten :");
		String hoten = sc.nextLine();
		
		System.out.print("Nhap lop: ");
		String lop = sc.nextLine();
		
		System.out.print("Nhap diem Nhap mon lap trinh = ");
		float diemnmlt = sc.nextFloat();
		
		System.out.print("Nhap diem Ky thuat lap trinh = ");
		float diemktlt = sc.nextFloat();
		
		System.out.println("Ho ten :" + hoten);
		System.out.println("Lop: "+ lop);
		System.out.println("Ket qua hoc tap cac mon lap trinh:");
		System.out.println("1. Nhap mon lap trinh: " + diemnmlt + " (diem chu: " + DiemChu(diemnmlt) + ", xep loai: " + XepLoai(diemnmlt) + ")");
        System.out.println("2. Ky thuat lap trinh: " + diemktlt + " (diem chu: " + DiemChu(diemktlt) + ", xep loai: " + XepLoai(diemktlt) + ")");
	}
	public static String DiemChu(float diem) {
		if(diem >= 8.5) return "A";
		else if (diem >= 7.0) return "B";
		else if (diem >= 5.5) return "C";
		else if (diem >= 4.0) return "D";
		else return "F";
	}
	public static String XepLoai(float diem) {
		if(diem >= 8.5) return "Gioi";
		else if (diem >= 7.0) return "Kha";
		else if (diem >= 5.5) return "Trung";
		else if (diem >= 4.0) return "Yeu";
		else return "Kem";
	}

}
