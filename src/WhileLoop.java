import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        int n;
        System.out.print("Enter the number n: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        while (n>=1) {
            System.out.println("Love You Anju");
            --n;
        }
    }
}
