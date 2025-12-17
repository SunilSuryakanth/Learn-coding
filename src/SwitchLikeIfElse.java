import java.util.Scanner;

public class SwitchLikeIfElse {
    public static void main(String[] args) {
        int a,b,choice;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
        System.out.print("Please Select the choice: ");
        choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Addition is: " + (a+b));
        } else if (choice == 2) {
            System.out.println("Subtraction is: " + (a-b));
        } else if (choice == 3) {
            System.out.println("Multiplication is: " + (a*b));
        } else if (choice == 4) {
            System.out.println("Subtraction is: " + (a/b));
        } else {
            System.out.println("Invalid input choice");
        }
    }
}
