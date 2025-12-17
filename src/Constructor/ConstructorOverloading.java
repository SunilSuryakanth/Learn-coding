package Constructor;

public class ConstructorOverloading {
    int a; double b; String c;
    ConstructorOverloading() {
        a = 344; b=3.5; c = "Anju";
    }
    ConstructorOverloading(int x) {
        a = x;
    }
    ConstructorOverloading(double y, String z) {
        b = y; c = z;
    }
}
class check3 {
    public static void main(String[] args) {
        ConstructorOverloading c = new ConstructorOverloading();
        ConstructorOverloading c2 = new ConstructorOverloading(34);
        ConstructorOverloading c3 = new ConstructorOverloading(343.5,"Sunil");

        System.out.println(c.a + " " + c.b + " " + c.c);
        System.out.println(c2.a);
        System.out.println(c3.b + " " + c3.c);
    }
}
