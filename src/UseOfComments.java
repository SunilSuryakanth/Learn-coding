               // Java Comments Single line Comments /* Java Comments */ Multilevel Comments

public class UseOfComments {
    int a = 3; // Instance variable // this call with object
    static int b = 2; // Static variable // static call directly
    public static void main(String[] args) {
        int c = 4; // Local variable // this is calls directly
        final int D = 5; // Final Variable // Always define with Upper case // final cant be change

        UseOfComments u = new UseOfComments(); // Object creation
        System.out.println(u.a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(D);
    }
}
