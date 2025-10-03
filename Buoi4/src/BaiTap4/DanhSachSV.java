package BaiTap4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class DanhSachSV {
	static String DSSV() {
		String ho[] = {"Nguyễn", "Lê", "Hồ", "Hoàng", "Phạm"};
		String dem[] = {"Phi", "Thiện", "Nhật", "Đình", "Bảo"};
		String ten[] = {"Nam", "Luân", "Long", "Trung", "Nhân"};
		String nganh[] = {"Kinh tế", "CNTT", "Điện tử", "Báo chí truyền thông", "Cơ khí"};
		Random rd = new Random();
		int h = rd.nextInt(5);
		int d = rd.nextInt(5);
		int t = rd.nextInt(5);
		int ng = rd.nextInt(5);
		return ho[h] + " " + dem[d] + " " + ten[t] + " " + nganh[ng];
	}
	static void ghiFile(String fileName, String[] danhSach) throws IOException {
		String url = "D:\\Nam_Nhom13\\DanhSachSV.txt";
		FileWriter fw = new FileWriter(url);
		BufferedWriter bw = new BufferedWriter(fw);
		for (int i = 0; i < danhSach.length ; i++) {
			bw.write(danhSach[i]);
			bw.newLine();
		}
		bw.close();
	}
	
	public static void main(String[] args) throws IOException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap so luong sinh vien: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		String[] danhSach = new String[n];
		Random rd = new Random();
		
		for (int i = 0 ; i < n ; i++) {
			String hoVaTenNganh = DSSV();
			double diemTB = Math.round((rd.nextDouble() *10) *10.0) / 10.0;
			danhSach[i] = (i + 1) + " " + hoVaTenNganh + " " + diemTB;
		}
		
		ghiFile("D:\\Nam_Nhom13\\DanhSachSV.txt", danhSach);
		
		String maxSV = danhSach[0], minSV = danhSach[0];
		String[] parts = maxSV.split(" ");
		double maxDiem = Double.parseDouble(parts[parts.length - 1]);

		parts = minSV.split(" ");
		double minDiem = Double.parseDouble(parts[parts.length - 1]);

		
		for (int i = 1; i<n; i++) {
			String[] svParts = danhSach[i].split(" ");
			double diem = Double.parseDouble(svParts[svParts.length - 1]);

			if(diem > maxDiem) {
				maxDiem = diem;
				maxSV = danhSach[i];
			}
			if(diem < maxDiem) {
				minDiem = diem;
				minSV = danhSach[i];
			}
		}
		
		System.out.println("Sinh vien co diem thap nhat: " + minSV);
		System.out.println("Sinh vien co diem cao nhat: " + maxSV);
			
		sc.close();

	}

}