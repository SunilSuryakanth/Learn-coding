import java.util.Scanner;

      /*Find Greaterst number among three number
      input 10 20 30 ---->30;
       */

public class FindGreatOfThreeNUm {
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the a: ");
        a = sc.nextInt();
        System.out.println("Enter the b: ");
        b = sc.nextInt();
        System.out.println("Enter the c: ");
        c = sc.nextInt();

        if (a>b) {
            if (a>c) {
                System.out.println("A is greater the number is: " + a);
            } else {
                System.out.println("C is greater the number is: " + c);
            }
        } else {
            if (b > c) {
                System.out.println("b is greater the number is: " + b);
            } else {
                System.out.println("C is greater the number is: " + c);
            }
        }
    }
}
