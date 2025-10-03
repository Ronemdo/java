package BT4;

import java.util.Scanner;

public class SoNguyenTo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Nhap so nguyen duong n = ");
		int  n = sc.nextInt();
		
		int tong = 0;
		
		System.out.println("Cac so nguyen to nho hon " + n + " la: ");
		
		for(int i = 2; i <= n; i++) {
			if (soNT(i)) {
				System.out.println(i + " ");
				tong += i;
			}
		}
		System.out.println("Tong cac so nguyen to nho hon hoac bang " + n + "la: " + tong);
	}
	public static boolean soNT(int k) {
		if (k <=1 ) return false;
		for(int i = 2;i <= Math.sqrt(k);i++ ) {
			if(k % i == 0)
				return false;
		}
		return true;
	}
}
