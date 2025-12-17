import java.util.Scanner;

public class Fibonaci {
    // 0 1 1 2 3 5 8 13....
    public static void main(String[] args) {
        int i,a=0,b=1,c,term;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter term which you want to print fibonacci: ");
        term = sc.nextInt(); // 5
        for (i=1; i<=term; i++) { // 1 2 3 4 5
            System.out.print(a+ " "); // 0 1 1 2 3
            c = a+b; // 1 2 3 5 8
            a = b; // 1 1 2 3 5
            b = c; // 1 2 3 5 8
        }
    }
}
