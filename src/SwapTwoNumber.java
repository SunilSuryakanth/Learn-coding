 /* Swap of Two Numbers;
 Ram ---> 10 shyam ---> 20;
 Ram --->20 <---> Raju(Temp) <----> Shyam ---> 10
  */

 import java.util.Scanner;

 public class SwapTwoNumber {
    public static void main(String[] args) {
        int Ram, Shyam , Raju;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Ram Amount: ");
        Ram = sc.nextInt(); //10
        System.out.println("Enter the Shyam Amount: ");
        Shyam = sc.nextInt(); //20
        System.out.println("Before swping amount " + Ram + " " + Shyam);
        Raju = Ram; //Raju(Temp) = 10;
        Ram = Shyam; // Ram = 20;
        Shyam = Raju; //Shyam = 10;
        System.out.println("After swaping amount " + Ram + " " + Shyam);
    }
}