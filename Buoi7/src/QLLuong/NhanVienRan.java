package QLLuong;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NhanVienRan {
	private static final String[] HO = {"Nguyễn", "Đoàn", "Hoàng", "Phạm", "Trần"};
	private static final String[] TEN = {"Nam", "Thỏ", "Mèo", "Chó", "Chuột"};
	private static final Random rd = new Random();
	private static final DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");


public static String TaoTen() {
	return HO[rd.nextInt(HO.length)] + " " + TEN[rd.nextInt(TEN.length)];
}

public static LocalDate TaoNgay(LocalDate bd, LocalDate kt) {
	 long daysBetween = ChronoUnit.DAYS.between(bd, kt);
     return bd.plusDays(rd.nextInt((int) daysBetween + 1));
 }



public static List<NhanVien> taoDanhSachNhanVien() {
    List<NhanVien> danhSach = new ArrayList<>();

    for (int i = 1; i <= 20; i++) {
        danhSach.add(new NhanVienBienChe(
            "BC" + String.format("%03d", i), TaoTen(),
            TaoNgay(LocalDate.of(1980, 1, 1), LocalDate.of(2002, 12, 31)),
            2.0 + (rd.nextDouble() * 6.5),
            TaoNgay(LocalDate.of(2000, 1, 1), LocalDate.of(2020, 12, 31))
        ));
    }

    for (int i = 1; i <= 20; i++) {
        danhSach.add(new NhanVienHopDong(
            "HD" + String.format("%03d", i), TaoTen(),
            TaoNgay(LocalDate.of(1980, 1, 1), LocalDate.of(2002, 12, 31)),
            rd.nextInt(31)
        ));
    }

    return danhSach;
}

public static void luuDanhSachNhanVien(List<NhanVien> danhSach, String filePath) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
        for (NhanVien nv : danhSach) {
            String ngaySinhStr = nv.ngaySinh.format(df);
            String line = nv instanceof NhanVienBienChe
                    ? String.format("%s|%s|%s|%d|%d|%.2f",
                    nv.maNhanVien, nv.hoTen, ngaySinhStr, nv.TinhTuoi(),
                    ((NhanVienBienChe) nv).TinhSoNamCongTac(), ((NhanVienBienChe) nv).getHsl())
                    : String.format("%s|%s|%s|%d",
                    nv.maNhanVien, nv.hoTen, ngaySinhStr, nv.TinhTuoi());

            writer.write(line);
            writer.newLine();
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}

