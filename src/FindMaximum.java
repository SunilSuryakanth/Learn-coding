import java.util.Scanner;

public class FindMaximum {
    public static void main(String[] args) {
        int first,second;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        first = sc.nextInt(); // 20
        System.out.print("Enter the second number: ");
        second = sc.nextInt(); // 30

        if (first>second) {
            System.out.println("First is greater the value is: " + first);
        } else if (second>first) {
            System.out.println("Second is greater the value is: " + second); // this line run
        } else {
            System.out.println("Two are same");
        }
    }
}
