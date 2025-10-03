package BaiTap1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a, b, tong;
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap a = ");
		a = sc.nextInt();
		System.out.print("Nhap b = ");
		b = sc.nextInt();
		tong = a + b;
		System.out.println(a + " + " + b + " = "+ tong);
		System.out.printf("%d + %d = %d ", a , b , tong);
		

	}

}
