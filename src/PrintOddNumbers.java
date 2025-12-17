import java.util.Scanner;

public class PrintOddNumbers {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter the n number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt(); // 5

        //using for loop
        for (int i=1; i<=n; i = i+2) {
            System.out.print(i + " "); //1 3 5
        }
        System.out.println();
        //using while loop
        int i=1;
        while (i<=n) {
            System.out.print(i + " "); // 1 3 5
            i = i+2;
        }
        System.out.println();
        //using do while loop
        int j=1;
        do {
            System.out.print(j + " "); // 1 3 5
            j = j+2;
        } while (j<=n);
    }
}
