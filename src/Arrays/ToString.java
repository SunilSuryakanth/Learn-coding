package Arrays;
import java.util.Arrays;

/* toString() asList() deepToString()
these are static methods off Arrays class
 */ // no need to create object
public class ToString {
    public static void main(String[] args) {
        int a[] = {3, 5,6,5,6};
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.asList(a)); //these print array refrence lyl : I@6acbc...; in IntegerType
        String  a2[] = {"Anju, Sunil, Mom"};
        System.out.println(Arrays.toString(a2));
        System.out.println(Arrays.asList(a2)); // these asList perfectly work with String type

        //deepToString method for multiDimensenal Array
        int arr[][]= {{1,2}, {3,4}};
        System.out.println(Arrays.deepToString(arr));
        System.out.println(Arrays.toString(arr)); //refrence print from this method

    }
}
