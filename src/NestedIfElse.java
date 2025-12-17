import java.util.Scanner;

public class NestedIfElse {
    public static void main(String[] args) {
        int number1, number2, number3;
        System.out.println("Enter three numbers: ");
        Scanner sc = new Scanner(System.in);
        number1 = sc.nextInt();
        number2 = sc.nextInt();
        number3 = sc.nextInt();

        if (number1 > number2) {
            if (number1 > number3) {
                System.out.println(number1 + " number1 is greater");
            } else {
                System.out.println(number3 + " number3 is greater");
            }
        } else {
            if (number2 > number3) {
                System.out.println(number2 + " number2 is greater");
            } else {
                System.out.println(number3 + " number3 is greater");
            }
        }
    }
}
