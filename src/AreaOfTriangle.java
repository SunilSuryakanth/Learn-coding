      /* Area if Triangle
      input a,b,c;
      1 find semiperimeter = (a+b+c)/2;
      2 Area of triangle with (sqrt) this is already in triangle
      area = Math.sqrt.(semipar * (semipar-a) *(semipar-b) *(semipar-c);
       */
      import java.util.Scanner;

 public class AreaOfTriangle {
    public static void main(String[] args) {
        int a,b,c, semiparimeter; double areaofTrangle;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side of a triangle: ");
        a = sc.nextInt(); //12
        b = sc.nextInt(); //16
        c = sc.nextInt(); //20

        semiparimeter = (a+b+c)/2; // (12+16+20)/2; 48/2 = 24;
        areaofTrangle = Math.sqrt(semiparimeter * (semiparimeter - a) * (semiparimeter-b) * (semiparimeter-c));
        // aOT = Math.sqrt(24 * (24-12) * (24-16) * (24-20));
        //aOT = Math.sqrt(24*(12)*(8)*(4);
        //aOT = Math.sqrt(9216);
        //aOT = 96;

        System.out.println("Area of trangle is: " + areaofTrangle);
    }
}
