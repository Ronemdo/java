package BaiTap2;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class Main {
	
	static void readFile() throws IOException {
		String url = "D:\\Nam_Nhom13\\sensorData.txt";
		FileInputStream fis = new FileInputStream(url);
		Scanner sc = new Scanner(fis);
		
		String line = sc.nextLine();
		String tgMin = "";
		double ndMin = Double.MAX_VALUE; 
		String tgMax = "";
		double ndMax = -Double.MAX_VALUE;
		String tgMinDA = "";
		double doAmMin =  Double.MAX_VALUE;
		String tgMaxDA = "";
		double doAmMax =  -Double.MAX_VALUE;
		double tongNhietDo = 0;
		int soLuong = 0;
		double tongDoAm = 0;
		int sl = 0;
		
		while (sc.hasNextLine()) {
			line = sc.nextLine();
			if(!line.startsWith("#") && !line.startsWith("?") && line.length()>0) {
			double nhietDo = Double.parseDouble(line.substring(6,8));
			double doAm = Double.parseDouble(line.substring(11,13));
			
				tongNhietDo += nhietDo;
				soLuong++;
				
				tongDoAm += doAm;
				sl++;
			
				if (ndMin > nhietDo) {
					ndMin = nhietDo;
					tgMin = line;
				}
				if (ndMax < nhietDo) {
					ndMax = nhietDo;
					tgMax = line;
				}
				if (doAmMin > doAm) {
					doAmMin = doAm;
					tgMinDA = line;
				}
				if (doAmMax < doAm) {
					doAmMax = doAm;
					tgMaxDA = line;
				}
		
			}
		}	
		double nhietDoTrungBinh = (soLuong > 0) ? (tongNhietDo/soLuong) : 0;
		double doAmTrungBinh = (sl > 0) ? (tongDoAm/sl) : 0;
		System.out.println("Nhiệt độ thấp nhất vào lúc 	: " + tgMin);
		System.out.println("Nhiệt độ cao nhất vào lúc 	: " + tgMax);
		System.out.println("Độ ẩm thấp nhất vào lúc 	: " + tgMinDA);
		System.out.println("Độ ẩm cao nhất vào lúc 		: " + tgMaxDA);
		System.out.println("Nhiệt độ trung bình 		: " + nhietDoTrungBinh);
		System.out.printf("Độ ẩm trung bình	        : %.4f  " , doAmTrungBinh);

		
	
	}

	public static void main(String[] args) throws IOException {
		readFile();
	}

}
