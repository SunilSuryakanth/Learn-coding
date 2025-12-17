/*   Enter Month number & print number of day in a month
     ex -> input 1 --> January 31 days
     this year 31 28 31 30 31 30 31 31 30 31 30 31
 */

import java.util.Scanner;

public class MonthNumbers {
    public static void main(String[] args) {
        int monthChose;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the month number: ");
        monthChose = sc.nextInt();

        if (monthChose == 1 ) {
            System.out.println("January 31 Days");
        } else if (monthChose == 2) {
            System.out.println("February");
        }else if (monthChose == 3) {
            System.out.println("March");
        }else if (monthChose == 4) {
            System.out.println("April");
        }else if (monthChose == 5) {
            System.out.println("May");
        }else if (monthChose == 6) {
            System.out.println("June");
        }else if (monthChose == 7) {
            System.out.println("July");
        }else if (monthChose == 8) {
            System.out.println("August");
        }else if (monthChose == 9) {
            System.out.println("September");
        }else if (monthChose == 10) {
            System.out.println("October");
        }else if (monthChose == 11) {
            System.out.println("November");
        }else if (monthChose == 12) {
            System.out.println("December");
        } else {
            System.out.println("Invalid month number input by the user");
        }
    }
}
