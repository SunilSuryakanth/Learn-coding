/* Reverse Number Program
input number 1234 ---> 4321;
 */

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        int number,remender;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which you want to reverse: ");
        number = sc.nextInt();

        while (number > 0) {
            remender = number % 10;
            System.out.print(remender);
            number = number / 10;
        }
    }
}
