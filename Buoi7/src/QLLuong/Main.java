package QLLuong;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		
	     List<NhanVien> danhSach = NhanVienRan.taoDanhSachNhanVien();

	        for (NhanVien nv : danhSach) {
	            nv.hienThi();
	        }

	        NhanVienRan.luuDanhSachNhanVien(danhSach, "D:\\Nam_Nhom13\\DSNhanVien.txt");
	        System.out.println("đã lưu vào file DSNhanVien");
	    }
	}