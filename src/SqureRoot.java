/* Find Square root of a number program
   input number 25 ----> 5;
   double m = Math.sqrt(number);
 */

import java.util.Scanner;

public class SqureRoot {
    public static void main(String[] args) {
        int number; double sqrtCheck;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number which you want to find squareRoot: ");
        number = sc.nextInt();
        sqrtCheck = Math.sqrt(number);
        System.out.println("Square root of " + number + "is: " + sqrtCheck);
    }
}
