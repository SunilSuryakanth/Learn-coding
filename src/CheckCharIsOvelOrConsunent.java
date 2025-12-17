import java.util.Scanner;

// input ch = a e i o u & A E I O U = vowel
// else consunent

public class CheckCharIsOvelOrConsunent {
    public static void main(String[] args) {
        char ch;
        System.out.print("Enter the character: ");
        Scanner sc = new Scanner(System.in);
        ch = sc.next().charAt(0);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("vowel");
        } else {
            System.out.println("Consunant");
        }
    }
}
