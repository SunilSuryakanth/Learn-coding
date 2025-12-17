import java.util.Scanner;

public class ClassDoWhile2 {
    static void doWhile() {
        int n = 5;
        do {
            System.out.println("Sunil");
            n++;
        }while (n<5);
    }
    public static void main(String[] args) {
        int m;
        System.out.print("Enter the m number: ");
        Scanner sc = new Scanner(System.in);
        m = sc.nextInt();

        do {
            System.out.println("Love You Anju");
            m++;
        } while (m<=10);
        doWhile();
    }
}
