import java.util.Scanner;

public class gioi2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập 3 canh :");
        int a;
        int b;
        int c;
        do {
            a = sc.nextInt();
             b = sc.nextInt();
             c = sc.nextInt();
             if(!(a + b <= c || a + c <= b || b + c <= a)){
            if (a * b <= c*c || a *c <= b*b || b *c <= a*a) {
                System.out.println("Tam giác vuông");
            } else if (a == b && a == c && c == b) {
                System.out.println("Tam giác đều");

            } else if (a == b || a == c || c == b) {
                System.out.println("Tam giác cân");

            }
            else {
                System.out.println("Tam giác thường");
            }}
             else {
                 System.out.println("nhập lại");
             }
        }while (a + b <= c || a + c <= b || b + c <= a);
    }
}
