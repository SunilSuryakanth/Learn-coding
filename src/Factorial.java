import java.util.Scanner;

/* Find factorial of a number
    input 5 ---> (5*4*3*2*1)   */
public class Factorial {
    public static void main(String[] args) {
        int n,i,factorial = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n number: "); // 6
        n = sc.nextInt();

        for (i=1; i<=n; i++) { // i = 1 2 3 4 5 6
            factorial = factorial * i;  //1*1=1,1*2=2,2*3=6,6*4=24,24*5=120,120*6=720
        }
        System.out.print("The number of factorial " + n + " is: " + factorial);
    }

}
