/* Area of squre program
area = side * side:
 */

import java.util.Scanner;

public class AreaOfSqure {
    public static void main(String[] args) {
        int side , area;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side of an area: ");
        side = sc.nextInt(); // side = 4
        area = side * side; // 4 * 4 = 16;
        System.out.println("Area of squre is: " + area);

    }
}
