package cau1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> lists = new ArrayList<>();

        // cho người dùng nhập dữ liệu
        System.out.print("Nhập vào số ngày chi tiêu : ");
        int n = Integer.parseInt(sc.nextLine());

        // kiểm tra dữ liệu
        if (n <= 0){
            System.out.println("Lỗi : Số lượng phần tử không hợp lệ");
            return;
        }

        // nhập mức chi tiêu từng ngày
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập mức chi tiêu ngày thứ %d : " , i+1);
            lists.add(Double.parseDouble(sc.nextLine()));
        }

        // các biến dùng để lưu kết quả
        Double total = 0.0;
        Double max = lists.getFirst();
        int maxDay = 0;
        Double min = lists.getFirst();
        int minDay = 0;
        Double avg = 0.0;
        int countDays = 0;

        // tính tổng chi tiêu
        for (int i = 0; i < lists.size(); i++) {
            total += lists.get(i);
        }

        // tìm ra chi tiêu thấp nhất và ngày
        for (int i = 0; i < lists.size(); i++) {
            if (lists.get(i) < min) {
                min = lists.get(i);
                minDay = i+1;
            }
        }

        // tìm ra chi tiêu cao nhất và ngày
        for (int i = 0; i < lists.size(); i++) {
            if (lists.get(i) > max) {
                max = lists.get(i);
                maxDay = i+1;
            }
        }

        // tính trung bình chi tiêu / ngày
        for (int i = 0; i < lists.size(); i++) {
            avg += lists.get(i);
        }
        avg = avg / n;

        // đếm số lượng ngày vượt chi tiêu trung bình
        for (int i = 0; i < lists.size(); i++) {
            if (lists.get(i) > avg) {
                countDays++;
            }
        }

        // hiển thị thông tin
        System.out.println("Tổng chi tiêu : " + total);
        System.out.printf("Chi tiêu nhiều nhất : %.1f (Ngày %d)\n" , max , maxDay);
        System.out.printf("Chi tiêu thấp nhất : %.1f (Ngày %d)\n" , min , minDay);
        System.out.printf("Trung bình / ngày : %.1f\n" , avg);
        System.out.println("Số ngày vượt trung bình : " + countDays);
    }
}
