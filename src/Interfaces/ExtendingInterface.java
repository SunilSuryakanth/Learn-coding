package Interfaces;

import java.util.Scanner;

interface Anju {
    void add();
}
interface Sunil extends Anju {
    void sub();
}
public class ExtendingInterface implements Sunil {
    int a,b;
    public void add() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers: ");
        a  = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Addition is: " + (a+b));
    }
    public void sub() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers: ");
        a  = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Subtraction is: " + (a-b));
    }
    public static void main(String[] args) {
      ExtendingInterface e = new ExtendingInterface();
      e.add(); e.sub();
    }
}
