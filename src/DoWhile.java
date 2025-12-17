import java.util.Scanner;

public class DoWhile {
    static void falsedowhile() {
        int n = 1;
        do {
            System.out.println("Hey bro");
            n++;
        } while (n>10); //false condition still execute once
    }
    public static void main(String[] args) {
        int m;
        System.out.print("Enter the m Number: ");
        Scanner sc = new Scanner(System.in);
        m = sc.nextInt();
        do {
            System.out.println("Sunil");
            m--;
        } while (m>=1);
        falsedowhile(); // Hey bro
    }
}
