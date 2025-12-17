package Exception;

import java.util.Scanner;

public class ArithmaticException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter the number of a and b: ");
        a = sc.nextInt();
        b = sc.nextInt();
        try {
            c = a/b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("Can't divide by zero");
            System.out.println(e);
        }
        System.out.println("Main thread ended");
    }
}
