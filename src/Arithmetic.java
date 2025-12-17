import java.util.Scanner;

               // Arithmetic Operator

public class Arithmetic {
    public static void main(String[] args) {
        int a , b;
        System.out.print("Enter first number: ");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.println("Addition is: " + (a+b));
        System.out.println("Subtraction is: " + (a-b));
        System.out.println("Devison is: " + (a/b));
        System.out.println("Multiplication is: " + (a*b));
        System.out.println("Remainder is: " + (a%b));
    }
}
