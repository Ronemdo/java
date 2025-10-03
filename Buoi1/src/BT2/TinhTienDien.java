package BT2;

import java.util.Scanner;

public class TinhTienDien {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Nhap vao so kWh dau thang = ");
		int kWhdauthang = sc.nextInt();
		
		System.out.println("Nhap vao so kWh cuoi thang = ");
		int kWhcuoithang = sc.nextInt();
		
		int kWhsudung = kWhcuoithang - kWhdauthang;
		double tiendien = tinhtien(kWhsudung);
		
		System.out.println("So tien phai la : " + tiendien + "vnd");
	}
	public static double tinhtien(int kWhsudung) {
		double tien = 0;
		
		if(kWhsudung <=50 ) {
			tien = kWhsudung * 1678;
		}else if (kWhsudung <= 100) {
			tien = 50 * 1678 + (kWhsudung - 50) * 1734;
		}else if (kWhsudung <= 200) {
			tien = 50 * 1678 + 50 * 1734 + (kWhsudung - 100) * 2014;
		}else if (kWhsudung <= 300) {
			tien = 50 * 1678 + 50 * 1734 + 100 * 2014 + (kWhsudung - 200)*2536;
		}else if (kWhsudung <= 400) {
			tien = 50 * 1678 + 50 * 1734 + 100 * 2014 + 100 * 2536 + (kWhsudung - 300)*2834;
		}else{
			tien = 50 * 1678 + 50 * 1734 + 10 * 2014 + 100 + 2536 + 100 * 2834 + (kWhsudung - 400)*2927;
		}
		return tien;
	}
}