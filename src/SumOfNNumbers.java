import java.util.Scanner;

public class SumOfNNumbers {
    public static void main(String[] args) {
        int n,sum=0 ,sum2=0,sum3=0;
        System.out.print("Enter the n number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

          // using for loop
        for (int i=1; i<=n; i++) {
            sum = sum+ i;
        }
        System.out.print("Sum of first " + n + " number is: " + sum);
        System.out.println();
        // using while loop
        int i=1;
        while (i<=n) {
            sum2 = sum2+i;
            i++;
        }
        System.out.print("Sum of first " + n + " number is: " + sum2);
        System.out.println();

        //using do while loop
        int j=1;
        do {
            sum3 = sum3+j;
            j++;
        } while (j<=n);
        System.out.print("Sum of first " + n + " number is: " + sum3);
    }
}
