package BaiTap6;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class QLSinhVien {
	public static void main(String[] args) {
		//2
		SinhVien sv1 = new SinhVien("Nguyễn Nhật Nam","14/09/2004",8.5);
		SinhVien sv2 = new SinhVien("Nguyễn Thiện Nhân","05/04/2013",7.5);
		SinhVien sv3 = new SinhVien();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập thông tin sinh viên: ");
		System.out.println("Họ tên: ");sv3.setHoTen(sc.nextLine());
		System.out.println("Ngày sinh: ");sv3.setNgaySinh(sc.nextLine());
		System.out.println("Điểm trung bình: ");sv3.setDiemTB(sc.nextDouble());
		
		System.out.println("Danh sách sinh viên: ");
		sv1.hienThi();
		sv2.hienThi();
		sv3.hienThi();
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\Nam_Nhom13\\DanhSachSV.txt"))) {
	            writer.write("Họ Tên,Ngày Sinh,Tuổi,Điểm Trung Bình,Điểm Chữ,Xếp Loại\n");
	            writer.write(sv1.toFileString() + "\n");
	            writer.write(sv2.toFileString() + "\n");
	            writer.write(sv3.toFileString() + "\n");
	     } catch (IOException e) {
	            e.printStackTrace();
	        }
		
		//3
		String[] ho = {"Nguyễn", "Trần", "Lê", "Phạm", "Hoàng"};
        String[] ten = {"An", "Nam", "Châu", "Duy", "Mai"};
        Random rand = new Random();
        List<SinhVien> danhSach = new ArrayList<>();
        
        for (int i = 0; i < 20; i++) {
            String hoTen = ho[rand.nextInt(ho.length)] + " " + ten[rand.nextInt(ten.length)];
            int ngay = rand.nextInt(28) + 1;
            int thang = rand.nextInt(12) + 1;
            int nam = rand.nextInt(5) + 2000;
            String ngaySinh = String.format("%02d/%02d/%d", ngay, thang, nam);
            double diemTB = rand.nextDouble() * 10;
            danhSach.add(new SinhVien(hoTen, ngaySinh, diemTB));
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\Nam_Nhom13\\DanhSachSV2.txt"))) {
            writer.write("Họ Tên, Ngày Sinh, Tuổi, Điểm Trung Bình, Điểm Chữ, Xếp Loại\n");
            for (SinhVien sv : danhSach) {
                writer.write(sv.toFileString() + "\n");
            }
            System.out.println("Danh sách 20 sinh viên đã được lưu vào file DanhSachSV2.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        danhSach.sort((a, b) -> Double.compare(b.getDiemTB(), a.getDiemTB()));
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\Nam_Nhom13\\top5.txt"))) {
            writer.write("Họ Tên, Ngày Sinh, Tuổi, Điểm Trung Bình, Điểm Chữ,Xếp Loại\n");
            for (int i = 0; i < 5; i++) {
                writer.write(danhSach.get(i).toFileString() + "\n");
            }
            System.out.println("Danh sách 5 sinh viên có điểm cao nhất đã được lưu vào file top5.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
