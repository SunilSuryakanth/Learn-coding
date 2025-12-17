import java.util.Scanner;

/* Calculate Power of a number;
 input int n = 5;
 int power p = 3;
 result = 1; // because when we calculating multiplication
 we use as initializaltion is 1;
 we we add when we initialize like result = 0;
 final 5 * 5 * 5 = 125;
 */

public class PowerCalculator {
    public static void main(String[] args) {
        int n, power, result = 1; //result 1 because we are multipling here thats why
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n number: ");
        n = sc.nextInt();
        System.out.print("Enter the power which you want to calculate: ");
        power = sc.nextInt();

        for (int i=1; i<=power; i++) {
            result = result * n;
        }
        System.out.println("Finale ans of the number is: " + result);
    }
}
