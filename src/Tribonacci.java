import java.util.Scanner;

public class Tribonacci {
    // 0 1 2 3 6 11
    public static void main(String[] args) {
        int i,term,a=0,b=1,c=2,d;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the term where you want to print fibonacci: ");
        term = sc.nextInt(); // 6
        for (i=1; i<=term; i++) { // 1 2 3
            System.out.print(a+ " "); // 0 1 2
            d = a+b+c; // 0 1 2 3
            a=b;
            b=c;
            c=d;
        }
    }
}
