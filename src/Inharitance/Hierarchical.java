package Inharitance;

import java.util.Scanner;

public class Hierarchical {
    void input() {
        System.out.print("Enter your name: ");
    }
}
class subClass1 extends Hierarchical {
    void show() {
    Scanner sc = new Scanner(System.in);
    String name = sc.nextLine();    
        System.out.println("My name is: " + name);
   }
}
class subClass2 extends Hierarchical {
    void display() {
        Scanner sc = new Scanner(System.in);
        String name2 = sc.nextLine();
        System.out.println("My name is: " + name2);
    }
}
class testSubclasses {
    public static void main(String[] args) {
        subClass1 s1 = new subClass1();
        subClass2 s2 = new subClass2();
        s1.input(); s1.show(); s2.input(); s2.display();
    }
}


