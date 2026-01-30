package org.example;

import com.sun.source.util.SourcePositions;

import javax.xml.transform.Source;
import javax.xml.transform.SourceLocator;
import java.lang.classfile.attribute.SourceFileAttribute;
import java.net.SocketOption;
import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        // Bài 1: Viết chương trình Java nhập vào bán kính r của hình tròn (số thực) tính chu vi, diện tích, đường kính
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ban kinh: ");
        double banKinh = sc.nextDouble(); //Nhap ban kinh tu ban phim
        //Cong thuc
        double chuVi = 2 * Math.PI * banKinh;
        double dienTich = Math.PI * banKinh * banKinh;
        double duongKinh = 2 * banKinh;
        // In ra ket qua
        System.out.println("Chu vi la: " + chuVi);
        System.out.println("Dien tich la : " + dienTich);
        System.out.println("Duong kinh la: " + duongKinh);

        //Bài 2: Viết chương trình Java nhập vào hai số thực a và b là độ dài hai cạnh góc vuông của tam giác vuông, tính độ dài cạnh huyền, chu vi và diện tích.
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so thuc a: ");
        double a = sc.nextDouble();
        System.out.println("Nhap so thuc b: ");
        double b = sc.nextDouble();
        //Cong thuc
        double canhHuyen = Math.sqrt(a * a + b * b);
        double chuVi = a + b + canhHuyen;
        double dienTich = (a * b) / 2;
        // In ra ket qua
        System.out.println("Do dai canh huyen la: " + canhHuyen);
        System.out.println("Chu vi tam giac: " + chuVi);
        System.out.println("Dien tich tam giac: " + dienTich);

        //Bài 3: Viết chương trình Java nhập vào nhiệt độ C (độ C – Celsius) đổi và in ra  theo nhiệt độ theo độ F (Fahrenheit), nhiệt độ theo độ K (Kelvin).
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao nhiet do C: ");
        double nhietDoC = sc.nextDouble();
        //Cong thuc
        double nhietDoF = nhietDoC * 9 / 5 + 32;
        double nhietDoK = nhietDoC + 273.15;
        // In ra ket qua
        System.out.println("Nhiet do theo do F la: " + nhietDoF);
        System.out.println("Nhiet do theo do K la: " + nhietDoK);

        //Bài 4: Viết chương trình Java nhập vào số điện tiêu thụ kWh (số nguyên dương). Giả sử giá điện cố định là 3,000 đồng/kWh. Tính tiền điện.
        Scanner sc = new Scanner(System.in);
        System.out.println("So dien tieu thu la: ");
        int kWh = sc.nextInt();
        //Cong thuc
        int tienDien = kWh * 3000;
        // In ra ket qua
        System.out.println("Tong so tien dien phai tra la: " + tienDien);

        //Bài 5: Viết chương trình Java nhập vào chiều cao, cân nặng. Tính chỉ số BMI.
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap chieu cao(m): ");
        double chieuCao = sc.nextDouble();
        System.out.println("Nhap can nang(kg): ");
        double canNang = sc.nextDouble();
        //Cong thuc
        double iBM = canNang / (chieuCao * chieuCao);
        // In ra ket qua
        System.out.println("Chi so IBM la: " + iBM);

        //Bài 6: Viết chương trình Java nhập vào một số nguyên dương n có 3 chữ số. Tách chữ số thành hàng trăm, hàng chục, hàng đơn vị và tính tổng các chữ số của n.
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so nguyen duong n co 3 chu so la: ");
        int n = sc.nextInt();
        //Cong thuc
        int hangTram = n / 100;
        int hangChuc = (n / 10) % 10;
        int hangDonVi = n % 10;
        int tongCacChuSo = hangTram + hangChuc + hangDonVi;
        // In ra ket qua
        System.out.println("Chu so hang tram la: " + hangTram);
        System.out.println("Chu so hang chuc la: " + hangChuc);
        System.out.println("Chu so hang don vi la: " + hangDonVi);
        System.out.println("Tong cac chu so cua n la: " + tongCacChuSo);

        //Bài 7: Viết chương trình Java nhập vào: Giờ (h), Phút (m), Giây (s). Tính tồng số giây tương ứng.
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap gio(h): ");
        int h = sc.nextInt();
        System.out.println("Nhap phut(m): ");
        int m = sc.nextInt();
        System.out.println("Nhap giay(s):");
        int s = sc.nextInt();
        //Cong thuc
        int totalSeconds = h * 3600 + m * 60 + s;
        // In ra ket qua
        System.out.println("Tong so giay tuong ung la: " + totalSeconds);

        //Bài 8: Viết chương trình Java nhập vào hai số thực a và b. So sánh hai số: số lớn hơn, số nhỏ hơn, kiểm tra hai số có bằng nhau hay không?
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap gia tri a: ");
        double a = sc.nextDouble();
        System.out.println("Nhap gia tri b: ");
        double b = sc.nextDouble();
        //Cong thuc
        double soLonHon = Math.max(a,b);
        double soNhoHon = Math.min(a,b);
        boolean check = (a==b);
        // In ra ket qua
        System.out.println("So lon nhat la: " + soLonHon);
        System.out.println("So nho nhat la: " + soNhoHon);
        System.out.println("Gia tri cua check la: " + check);



















    }
    }

