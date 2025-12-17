import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int first, second, choice;
        System.out.print("Enter first number: ");
        first = sc.nextInt();
        System.out.print("Enter second number: ");
        second = sc.nextInt();
        System.out.print("Please select the choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1: System.out.println("Addition is: " + (first + second));
                break;
            case 2: System.out.println("Subtraction is: " + (first - second));
                break;
            case 3: System.out.println("Multiplication is: " + (first * second));
                break;
            case 4: System.out.println("Division is: " + (first / second));
                break;
            default:
                System.out.println("Invalid input choice: ");
        }
    }
}
