import java.util.Scanner;

public class PalindromeWithString {
    public static void main(String[] args) {
        int number,reminder,compare; String palindrom = "";
        Scanner sc = new Scanner(System.in);
        number = sc.nextInt();
        compare = number;

        while (number>0) {
            reminder = number%10;
            palindrom = palindrom + reminder;
            number = number/10;
        }
        System.out.println(palindrom);
        if (compare == Integer.parseInt(palindrom)) {
            System.out.println("Palindrome ");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
