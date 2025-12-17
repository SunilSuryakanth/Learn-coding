import java.util.Scanner;

public class IfElseIf {
    public static void main(String[] args) {
        int marks;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the student marks: ");
        marks = sc.nextInt();
        if (marks > 80) {
            System.out.println("Topper Student");
        } else if (marks <= 80 && marks >60) {
            System.out.println("First class Student");
        } else if (marks <= 60 && marks > 35) {
            System.out.println( "Just passed Student");
        } else {
            System.out.println("Failed Student");
        }
    }
}
