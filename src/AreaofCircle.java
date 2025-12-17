// Area of circle program
//area of circle formula = PI * r*r;
// PI = 22/7 or 3.14 // PI is a final value

import java.util.Scanner;

public class AreaofCircle {
    public static void main(String[] args) {
        int radius;
        final double PI = 3.14;
        double circle;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of area: ");
        radius = sc.nextInt();

        circle = PI*radius*radius;
        System.out.println("Circle value is: " + circle);

    }
}
