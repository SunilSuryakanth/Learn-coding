import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        int number;
        System.out.print("Enter any number: ");
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();

        if (number >= 0) {
            System.out.println("+ve Number");
        } else {
            System.out.println("-ve Number");
        }
    }
}
