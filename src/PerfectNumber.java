/* Perfect Number Program
   input number 6 ----> 1 2 3 4 5
   divisible by 6 -----> 1 2 3
   then add all the divisible 1+2+3 = 6; // 6 = 6;
   this is the perfect number
 */

import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        int number,sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number witch you want to check perfect or not: ");
        number = sc.nextInt();

        for (int i=1; i<number; i++) {
            if (number%i == 0) {
                sum = sum + i;
                System.out.print(i + " ");
            }
        }
        System.out.println(); // for new line
        if (number == sum) {
            System.out.println("Perfect number");
        } else {
            System.out.println("Not Perfect number");
        }
    }
}
