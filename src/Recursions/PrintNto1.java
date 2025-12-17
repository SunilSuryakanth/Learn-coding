package Recursions;

import java.util.Scanner;

public class PrintNto1 {
    public static void main(String[] args) {
        //print n to 1;
        int number;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        number = sc.nextInt();
        nTo1(number);
    }
    static void nTo1(int number) {
        if (number > 0) {
            System.out.print(number + " ");
            nTo1(number-1);
        }
    }
}
