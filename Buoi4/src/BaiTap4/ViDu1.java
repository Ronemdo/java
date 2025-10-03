package BaiTap4;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ViDu1 {
	//viết chương trình tạo n số nguyên ngẫu nhiên, lưu các số chẵn vào 1 mảng, 
	//các số lẻ vào 1 mảng khác
	
	public static void main(String[] args) {
		ArrayList<Integer> evenArr = new ArrayList<Integer>();
		ArrayList<Integer> oldArr = new ArrayList<Integer>();
		int n;
		Scanner sc = new Scanner(System.in);
		n = sc.nextInt();
		Random rd = new Random();
		for(int i = 0; i<n; i++) {
			int x = rd.nextInt(1,100);
			if(x%2==0)
				evenArr.add(x);
			else
				oldArr.add(x);
		}
		System.out.println(evenArr);
		System.out.println(oldArr);

	}

}
