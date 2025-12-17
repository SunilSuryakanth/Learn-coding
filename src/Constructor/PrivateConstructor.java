package Constructor;

public class PrivateConstructor {
    int a; double b; String c; boolean d;
    private PrivateConstructor() {
        a=33; b = 3.5; c = "Anju"; d = true;
        System.out.println(a + " " + b + " " + c + " " + d);
    }
    static void show() {
        System.out.println("Hello anju how are you ");
    }
    public static void main(String[] args) {
        PrivateConstructor p = new PrivateConstructor();
        show();
   }
}
