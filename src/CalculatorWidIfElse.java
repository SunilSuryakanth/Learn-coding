import java.util.Scanner;

   /* Calculator Program in java input n1,n2 --> (Select Operation) Result */

public class CalculatorWidIfElse {
    public static void main(String[] args) {
        int number1 , number2, choice, calculation;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        number1 = sc.nextInt();
        System.out.println("Enter second number: ");
        number2 = sc.nextInt();
        System.out.println("Select the choice: ");
        choice = sc.nextInt();

        if (choice== 1) {
            calculation =  number1 + number2;
            System.out.println("Addition is: " + calculation);
        } else if (choice == 2) {
            calculation = number1 - number2;
            System.out.println("Subtraction is: " + calculation);
        } else if (choice == 3) {
            calculation = number1 * number2;
            System.out.println("Multiplication is: " + calculation);
        } else if (choice == 4) {
            calculation = number1 / number2;
            System.out.println("Division is: " + calculation);
        } else if (choice == 5) {
            calculation = number1 % number2;
            System.out.println("Reminder is: " + calculation);
        } else {
            System.out.println("Invalid choice ");
        }
    }
}
