import java.util.Scanner;

public class xuatsac1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập một số từ 100 đến 999: ");
        int n = sc.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("Số nhập vào không hợp lệ");
        } else {
            int hundreds = n / 100;
            int tens = (n / 10) % 10;
            int units = n % 10;

            String result = "";
String result1="";
String result2="";


            switch (hundreds) {
                case 1:
                    result += "Một trăm ";
                    break;
                case 2:
                    result += "Hai trăm ";
                    break;
                case 3:
                    result += "Ba trăm ";
                    break;
                case 4:
                    result += "Bốn trăm ";
                    break;
                case 5:
                    result += "Năm trăm ";
                    break;
                case 6:
                    result += "Sáu trăm ";
                    break;
                case 7:
                    result += "Bảy trăm ";
                    break;
                case 8:
                    result += "Tám trăm ";
                    break;
                case 9:
                    result += "Chín trăm ";
                    break;
            }
            switch (tens) {
                case 0:
                    if (units != 0) result += "lẻ ";
                    break;
                case 1: result1 += "mười "; break;
                case 2: result1 += "hai mươi "; break;
                case 3: result1 += "ba mươi "; break;
                case 4: result1 += "bốn mươi "; break;
                case 5: result1 += "năm mươi "; break;
                case 6: result1 += "sáu mươi "; break;
                case 7: result1 += "bảy mươi "; break;
                case 8: result1 += "tám mươi "; break;
                case 9: result1 += "chín mươi "; break;
            }
            switch (units) {
                case 0: break;
                case 1: result2 += "một"; break;
                case 2: result2 += "hai"; break;
                case 3: result2 += "ba"; break;
                case 4: result2 += "bốn"; break;
                case 5: result2 += "năm"; break;
                case 6: result2 += "sáu"; break;
                case 7: result2 += "bảy"; break;
                case 8: result2 += "tám"; break;
                case 9: result2 += "chín"; break;
            }
            System.out.println("kết quả :"+result+result1+result2);
        }


    }
}