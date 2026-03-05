package cau3;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // cho người dùng nhập dữ liệu
        System.out.print("Nhập vào 1 số nguyên dương : ");
        int n = Integer.parseInt(sc.nextLine());

        // kiểm tra dữ liệu nhập
        if (n < 0){
            System.out.println("Lỗi : Không được nhập số âm");
            return;
        }

        Stack<Integer> stacks = new Stack<>();

        // vòng lặp dùng để tính sang số nhị phân
        while(true){
            int num = n  % 2;
            stacks.push(num);
            if (n / 2 == 0){
                break;
            }
            n = n / 2;
        }

        // hiển thị số nhị phân
        System.out.print("Số đã chuyển qua nhị phân : ");
        while (!stacks.isEmpty()){
            System.out.print(stacks.pop());
        }
    }
}
