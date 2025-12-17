 // Convert character lower to upper and vice verse */
 //input a to z ----> toUpperCase
 //input A To z -----> toLowerCase


 import java.util.Scanner;

 public class CharUpperLower {
    public static void main(String[] args) {
        char ch;
        System.out.print("Enter the charecter which you want to convertCase: ");
        Scanner sc = new Scanner(System.in);
        ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            System.out.println(Character.toUpperCase(ch));
        } else {
            System.out.println(Character.toLowerCase(ch));
        }
    }
}
