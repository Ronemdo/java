package BT3;

import java.util.Scanner;

public class MuaOto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Nhap so tien hien tai = ");
		double T = sc.nextDouble();
		
		System.out.println("Nhap lai suat hang thang = ");
		double x = sc.nextDouble();
		
		double R = 735000000;
		double xthang = x/100;
		
		int thang = (int) Math.ceil(Math.log(R/T) / Math.log(1+ xthang));
		
		System.out.println("So thang can thiet de mua o to : " + thang);

	}

}
