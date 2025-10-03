package test;

import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		int A[], n , tong = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập số lượng phần tử = ");
		n = sc.nextInt();
		
		A = new int[n];
		for (int i = 0; i < n; i++) {
			System.out.print("A["+(i+1)+"]=");
			A[i] = sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			tong += A[i];
		}
		System.out.println(tong);
	}

}
