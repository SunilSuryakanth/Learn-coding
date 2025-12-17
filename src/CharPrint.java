import java.util.Scanner;

public class CharPrint {
    public static void main(String[] args) {
        char ch;
        System.out.print("Please enter the character: ");
        Scanner sc = new Scanner(System.in);
        ch = sc.next().charAt(0); // by default zero for 1st position char print
        // ch= sc.next().charAt(3); // ch = anjuu = u;
        System.out.println(ch);
    }
}
