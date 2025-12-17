 /* swap of two numbers without using third variable
 a = 10 b = 20
 1 = 20 b = 10
  */
import java.util.Scanner;

 public class SwipeWithioutTemp {
    public static void main(String[] args) {
        int a ,b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers: ");
        a = sc.nextInt(); //10
        b = sc.nextInt(); //20
        System.out.println("Before swapping " + a + " " + b); // 10 20

        a = a+b; // a = 10 + 20 = 30;
        b = a-b; // b = 30 - 20 = 10;
        a = a-b; // a = 30 - 10 = 20;
        System.out.println("After swapping " + a + " " + b); // 20 10
    }
}
