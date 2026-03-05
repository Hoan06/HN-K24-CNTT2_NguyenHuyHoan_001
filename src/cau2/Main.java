package cau2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // người dùng nhập dữ liệu
        System.out.print("Nhập số lượng phần tử : ");
        int n = Integer.parseInt(sc.nextLine());

        // kiểm tra dữ liệu
        if (n <= 0 || n >= 100){
            System.out.println("Lỗi : Số lượng phần tử không hợp lệ");
            return;
        }

        // nhập giá trị từng phần tử vào mảng
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập giá trị phần tử thứ %d : " , i + 1);
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        // dùng map để đếm số lần xuất hiện
        Map<Integer, Integer> maps = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (maps.containsKey(arr[i])) {
                maps.put(arr[i], maps.get(arr[i]) + 1);
            } else {
                maps.put(arr[i], 1);
            }
        }

        // hiển thị thông tin
        for (Map.Entry<Integer, Integer> entry : maps.entrySet()) {
            System.out.printf("Số %d xuất hiện: %d lần\n" , entry.getKey(), entry.getValue());
        }
    }
}
