import java.util.Scanner;

public class kha1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;


            System.out.print("Nhập một số nguyên dương N: ");
            n = input.nextInt();

            if (n <= 0) {
                System.out.println("Số nhập vào không hợp lệ");

            }

            int sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("Tổng các số từ 1 đến " + n + " là: " + sum);

    }
}