import java.util.Scanner;

public class SumOfOddOrEven {
    public static void main(String[] args) {
        int n,i,sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n number: ");
        n = sc.nextInt(); // n=10; n=11;

        if(n%2 == 0) {
            for (i=0; i<=n; i= i+2) {
                sum = sum+i; // sum = 0+0=0, 0+2=2, 2+4=6, 6+6=12, 12+8=20, 20+10=30;
            }
            System.out.print("Sum of even number is: " + sum); //30
        } else {
            for (i=1; i<=n; i=i+2) {
                sum = sum+i; // sum = 0+1=1, 1+3=4, 4+5=9, 9+7=16, 16+9=25, 25+11=36;
            }
            System.out.print("Sum of Odd number is: " + sum); //36
        }
    }
}
