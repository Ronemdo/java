package BaiTap3;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
	
	static void readFile() throws IOException {
		String url = "D:\\Nam_Nhom13\\data.txt";
		FileInputStream fis = new FileInputStream(url);
		Scanner sc = new Scanner(fis);
		//đọc file và tìm sinh viên có điểm cao nhất
		
		
		String line = sc.nextLine();
		String svMax = "";
		double maxScore = 0;
		while (sc.hasNextLine()) {
			line = sc.nextLine();
			//cắt 3 ký tự cuối cùng trong line để lấy điểm
			double diem = Double.parseDouble(line.substring(line.length()-3)) ;
			if (maxScore < diem) {
				maxScore = diem;
				svMax = line;
			}
		}
		System.out.println("Sinh vien co diem cao nhat la: " + svMax);
		
	}

	public static void main(String[] args) throws IOException {
		readFile();

	}

}
