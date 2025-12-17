import java.util.Scanner;

public class FactWithRecursion {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n number: ");
        n = sc.nextInt();
        FactWithRecursion fact = new FactWithRecursion();
        int result = Factorial(n);
        System.out.println("Factorial is: " + result);
    }
   static int Factorial(int n) {
        if (n == 1 ) {
            return 1;
        } else {
           return n*Factorial(n-1);
        }
    }
}
