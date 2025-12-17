package Recursions;

import java.util.Scanner;

public class nNumberRecursion {
    // print n number using
    public static void main(String[] args) {

    int n;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n number: ");
    n = sc.nextInt();
    nNumber(n);
}
static void nNumber(int n) {
    if (n > 0) {
        nNumber(n - 1);
            System.out.print(n + " ");
        }
}
}
