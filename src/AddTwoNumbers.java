import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        int a,b,sum;
        System.out.print("Enter the first element: ");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        System.out.print("Enter the second element: ");
        b = sc.nextInt();

        sum = a+b;
        System.out.println("Addition is: " + sum);
    }
}
