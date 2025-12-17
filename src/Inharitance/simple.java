package Inharitance;

import java.util.Scanner;

public class simple {
    String name;
    int roll,subMarks;
    protected void input() { // protected also use
        System.out.println("Enter the name, roll number and totalMarks of subject:  ");
        Scanner sc = new Scanner(System.in);
        name = sc.nextLine();
        roll = sc.nextByte();
        subMarks = sc.nextInt();
    }
    private void print() { // coz private not accesiable is sub class
        System.out.println("no use in sub class");
    }
}
class Sunil extends simple {
    void section() {
        System.out.println("First section");
    }
    void display() {
        System.out.println(name + " " +roll + " " + subMarks );
    }
    public static void main(String[] args) {
        Sunil s = new Sunil();
        s.input();
        s.section();
        s.display();

    }
}
