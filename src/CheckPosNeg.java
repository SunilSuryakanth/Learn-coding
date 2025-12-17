/* Check number is positive or negative
input n>0 +ve number
input n<0 -ve number
input n = 0 nighter +ve nor -ve
 */
import java.util.Scanner;
public class CheckPosNeg {
    public static void main(String[] args) {
        int number;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        number = sc.nextInt();

        if (number < 0) {
            System.out.println("-ve number");
        } else if (number > 0) {
            System.out.println("+ve number");
        } else {
            System.out.println("number is Zero");
        }
    }
}
