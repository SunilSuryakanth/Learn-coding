/* Leap Year Program
1. Century (year %100==0 && year% 400 == 0) lyk 2000, 2400, 2800
2. Yearly (Year %100!=0 && year%4 == 0)
1 & 2 are leap year
 */

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        int year;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year which you want to check: ");
        year = sc.nextInt(); //2024,2025

        if (year%100==0 && year%400==0 || year%100!=0 && year%4==0) { // Leap Year,Not Leap Year
            System.out.println("Leap Year");
        } else {
            System.out.println("Not Leap Year");
        }
    }
}
