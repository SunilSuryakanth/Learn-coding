package Interfaces;

import java.util.Scanner;

public interface Client {
    void input(); // this is by default public + abstract
    void output(); // this all method in interface By default p and a
}
class SunilDeveloper implements Client {
    String name; int salary;
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the user name: ");
        name = sc.nextLine();
        System.out.println("Enter the salary of user: ");
        salary = sc.nextInt();
    }
    public void output() {
        System.out.println(name + " " + salary);
    }
    public static void main(String[] args) {
        Client c = new SunilDeveloper();
        // SunilDeveloper s = new SunilDeveloper();
        // this both right right
        c.input(); c.output();
    }
}

