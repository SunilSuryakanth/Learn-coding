/* Sum of digits
input number 1234 ----> (1+2+3+4) = 10
 */

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        int number,remender,sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which you want to find sum of digits: ");
        number = sc.nextInt();
        while (number > 0) {
            remender = number % 10;
            sum = sum + remender;
            number = number/10;
        }
        System.out.println("\nSum of digits is: " + sum);
        //usign do while loop
        do {
            remender = number % 10;
            sum = sum + remender;
            number = number/10;
        } while (number>0);
        System.out.println("Sum of digits is: " + sum);

    }
}
