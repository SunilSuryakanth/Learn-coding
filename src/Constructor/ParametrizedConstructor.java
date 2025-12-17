package Constructor;

public class ParametrizedConstructor {
    int x; String y;
    ParametrizedConstructor(int a,String b) {
        x = a; y = b;
    }
    ParametrizedConstructor(int a,int b) {
        System.out.println(a + " " + b);
    }
    void show() {
        System.out.println(x + " " + y);
    }
}
class testMain {
    public static void main(String[] args) {
        ParametrizedConstructor p = new ParametrizedConstructor(33,"anju");
        ParametrizedConstructor ref = new ParametrizedConstructor(45,6);
        // direct calling no need to use with obj
        p.show();
    }
}
