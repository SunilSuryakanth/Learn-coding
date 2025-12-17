import java.util.Scanner;

public class PrintEvenNumbers {
    public static void main(String[] args) {
        int n,count = 0,count2=0,count3=0;
        System.out.print("Enter n number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt(); //10

        //using for loop
        for (int i=0; i<=n; i=i+2) {
            System.out.print(i + " "); // 0 2 4 6 8 10
            count++; // 1 2 3 4 5 6 total = 6times
        }
        System.out.println("\n" + count); // for new line + count also print in new line that's why we write "\n ";
        //using while loop
        int j=0;
        while (j<=n) {
            System.out.print(j + " "); // 0 2 4 6 8 10
            j = j+ 2;
            count2++; // 1 2 3 4 5 6 total = 6times
        }
        System.out.println("\n" + count2);
        //using do while loop
        int i=0;
        do {
            System.out.print(i + " "); // 0 2 4 6 8 10
            i = i+2;
            count3++;  // 1 2 3 4 5 6
        } while (i<=n);
        System.out.println("\n" + count3);
    }
}
