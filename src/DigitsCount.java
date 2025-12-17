import java.util.Scanner;

   /* count number of digits
   ex = int n = 54343 ---> 5 digits;
    */
public class DigitsCount {
    public static void main(String[] args) {
        int n,count=0;
        System.out.print("Enter the n number: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt(); // 230

        //using for loop
        for (; n!=0; n = n/10, count++) {
        }
        System.out.println("Number of digits is: " + count); // final ans is = 3 digits

        //using while loop this is best loop for this typ programs
        while (n>0) { //230>0 true , 23>0 true, 2>0 true , 0>0 false
            n = n/10; //230/10 = 23 , 23/10 = 2, 2/10 = 0.2 probably 0
            count++;  // 1 2 3 // program terminate here
        }
        System.out.println("Number of digits is: " + count); // final ans is = 3 digits
    }
}
