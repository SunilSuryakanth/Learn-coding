package Inharitance;

import java.util.Scanner;

public class MultiLevel {
    static int a,b;
    void add() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the a and b values for addition: ");
        a = sc.nextInt(); b = sc.nextInt();
        System.out.println("Addition is: " + (a+b));
    }
}
class sub1 extends MultiLevel {
    Scanner sc = new Scanner(System.in);
    protected void sub() {
        System.out.println("Enter the a and b values for subtraction: ");
        a = sc.nextInt(); b = sc.nextInt();
        System.out.println("Subtraction is " + (a-b));
    }
}
class sub2 extends sub1 {
    static Scanner sc = new Scanner(System.in);
    static void mul() {
        System.out.println("Enter the a and b values or multiplication: ");
        a = sc.nextInt(); b = sc.nextInt();
        System.out.println("Multiplication is: " + (a*b));
    }
    public static void main(String[] args) {
        sub2 s2 = new sub2();
        s2.add(); s2.sub(); mul();
    }
}
