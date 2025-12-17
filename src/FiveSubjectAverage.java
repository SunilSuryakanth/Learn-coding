import java.util.Scanner;

     /* Calculate average of marks of five subjects
     input 65, 45, 64 , 66, 76;
      */

public class FiveSubjectAverage {
    public static void main(String[] args) {
        int a,b,c,d,e;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        d = sc.nextInt();
        e = sc.nextInt();

        int sumOfMarks = (a+b+c+d+e);
        System.out.println("Total marks is: " + sumOfMarks);

        double average = sumOfMarks/5.0; // 5.0 coz average is double data type
        System.out.println("Avarage of 5 subject is: " + average);
    }
}
