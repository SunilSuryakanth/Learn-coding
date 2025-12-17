/*  Find factor of a number
    input 10 ---> 1 2 5 10  */

import java.util.Scanner;

public class Factor {
    public static void main(String[] args) {
        int number;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which you want to find factors: ");
        number = sc.nextInt(); // 100

        for (int i=1; i<=number; i++) {
            if (number%i == 0) {
                System.out.print(i + " "); // 1 2 4 5 10 20 25 50 100
            }
        }
    }
}
