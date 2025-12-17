import java.util.Scanner;

public class NaturalNumbersWithLoops {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter the n number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        
        //using for loop
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        //using while loop
        System.out.println();
        int i = 1;
        while (i <= n) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
        //using do while loop
        int m = 1;
        do {
            System.out.print(m + " ");
            m++;
        } while (m<=n);
    }
}