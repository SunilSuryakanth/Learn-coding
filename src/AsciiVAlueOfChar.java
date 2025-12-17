    // print asci value of charecter
    // ex A = 65;
    import java.util.Scanner;

    public class AsciiVAlueOfChar {
    public static void main(String[] args) {
        char ch;
        System.out.print("Enter the character: ");
        Scanner sc = new Scanner(System.in);
        ch = sc.next().charAt(0);

        int ascciConvert = ch;
        System.out.println("Asci value of " + ch + " is: " + ascciConvert);
    }
}
