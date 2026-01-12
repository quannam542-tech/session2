import java.util.Scanner;

public class gioi1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập 1 số :");
        double s=sc.nextDouble();
        double s1=-1;
        if(s<0) {
            s = s * s1;


        }

            double sum=0;
            int c;
            for(;s>0;s/=10) {
                c = (int)s % 10;
                sum += c;


            }
        System.out.println("kết quả:" + sum);

    }
}
