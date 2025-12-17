import java.util.Scanner;

public class UseMethods {
    static int a,b,add,sub,rem,div,mul;
    public static void main(String[] args) {
        input();
        process();
        output();
    }
    static void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        a = sc.nextInt();
        System.out.print("Now Enter the second number: ");
        b = sc.nextInt();
    }
    static void process() {
        add = a+b;
        sub = a-b;
        mul = a*b;
        div = a/b;
        rem = a%b;
    }
    static void output() {
        System.out.println("Addition: " + add);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + mul);
        System.out.println("Division: " + div);
        System.out.println("Remendr: " + rem);
    }
}
