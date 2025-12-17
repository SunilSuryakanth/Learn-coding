import java.util.Scanner;

public class OddEvenCheck {
    public static void main(String[] args) {
        System.out.print("Enter the number which you want to check: ");
        int n; String check;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

              // with if else statement
        if (n%2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }

              // with ternary operator
        check = (n%2 == 0) ? "Even " : "Odd ";
        System.out.println(check + "Number");
    }
}
