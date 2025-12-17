/* Rules of variable declaration */

public class Variables {
    public static void main(String[] args) {
        int d;
        int a = 5;
        System.out.println(a);
        int _a = 5;
        // int _ = 5; // Not possible
        System.out.println(_a);
        int $c = 5;
        // int $ = 5; // Not Possible
        System.out.println($c);
        int A2 = 5;
        System.out.println(A2);
        int a2 = 5;
        System.out.println(a2);
        // int 2a = 5; // not possible
        d = 10 ;
        System.out.println(d);
        // 10 = d; // not possible
        // int su m = 5; // not possible
        int su_m = 5;
        System.out.println(su_m);
        int su$m = 5;
        System.out.println(su$m);
        int nu$$s; // this is also possible in java latest version;
        int ab = 5;
        // System.out.println(AB); // Not possible coz var is case sensitive
        // int int  = 5; //Not possible // u cant use keywords as a var name

        //Syntax of variable = dataType VarName = value
        String str = "Anju";
        // int st ="Hello"; // Not possible
        System.out.println(str);
    }
}
