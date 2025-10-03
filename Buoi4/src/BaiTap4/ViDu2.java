package BaiTap4;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ViDu2 {
	static void fileCreate() throws IOException {
		String url = "D:\\Nam_Nhom13\\output.txt";
		FileWriter fw = new FileWriter(url);
		BufferedWriter bw = new BufferedWriter(fw);
		
		bw.write("Dong 1 "); //Ghi 1 dong, ghi xong khong xuong dong
		bw.write("Dong 2\n ");//Ghi 1 dong, ghi xong xuong dong moi
		bw.write("Dong 3");
		bw.close();
	}
	public static void main(String[] args) throws IOException {
		fileCreate();

	}

}
