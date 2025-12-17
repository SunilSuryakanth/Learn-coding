import java.util.Scanner;

/* Area of rectangle program
input length
input breath
formula length * breath;
 */

public class AreaOfRect {
    public static void main(String[] args) {
        int length ,breath,rectangle;
        System.out.print("Enter the length of area: ");
        Scanner sc = new Scanner(System.in);
        length = sc.nextInt(); // 5
        System.out.print("Now, Enter the breath of rectangle: ");
        breath = sc.nextInt(); // 6
        rectangle = length*breath;
        System.out.println("Area of rectangle is: " + rectangle); // 5 * 6 = 30
    }
}
