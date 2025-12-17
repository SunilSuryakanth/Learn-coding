package Arrays;
import java.util.Arrays;
 /* Compare Arrays
    1. ==
    2. equals */
public class CompareArray {
     static int a[] = {1,3,56,7,7};
     static int b[] = {1,3,56,7,7};

    static void equalsMethod() {
        if (Arrays.equals(a,b)) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
     public static void main(String[] args) {
        equalsMethod(); // this gives equal
         if (a == b) { // == compare only ref variable
             System.out.println("Equal");
         } else {
             System.out.println("Not Equal");
         }
     }
}
