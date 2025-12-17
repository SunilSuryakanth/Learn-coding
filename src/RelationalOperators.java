import java.util.Scanner;

                  //Relational Operators

public class RelationalOperators {
    public static void main(String[] args) {
        int a,b;
        System.out.print("Enter first number: ");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt(); // a = 10
        System.out.print("Enter second number: ");
        b = sc.nextInt(); // b = 5

        System.out.println("True/False: " + (a>b)); // true
        System.out.println("True/False: " + (a<b)); // false
        System.out.println("True/False: " + (a>=b)); // true
        System.out.println("True/False: " + (a<=b)); // false
        System.out.println("True/False: " + (a==b)); // false
        System.out.println("True/False: " + (a!=b)); // true
    }
}
