package BaiTap4;

import java.util.Random;
import java.util.Scanner;

public class ViDu3 {
	
	static String nameCreate() {
		String ho[] = {"Nguyễn", "Lê", "Hồ", "Hoàng", "Phạm"};
		String dem[] = {"Phi", "Thiện", "Nhật", "Đình", "Bảo"};
		String ten[] = {"Nam", "Luân", "Long", "Trung", "Nhân"};
		Random rd = new Random();
		int h = rd.nextInt(5);
		int d = rd.nextInt(5);
		int t = rd.nextInt(5);
		
		return ho[h] + " " + dem[d] + " " + ten[t];
		
	}

	public static void main(String[] args) {
		int n;
		Scanner sc = new Scanner(System.in);
		n =sc.nextInt();
		for (int i = 0;i<n;i++) 
			System.out.println(nameCreate());

	}

}






