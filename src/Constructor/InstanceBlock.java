package Constructor;

public class InstanceBlock {
    int a,b;
    void show() {
        a=5; b=6;
        System.out.println(a + " " + b);
    }
    static void print() {
        System.out.println("Hello anju");
    }
    InstanceBlock() {
        a=33; b=3;
        System.out.println(a + " " + b);
    }
    {
        a=3; b=33;
        System.out.println(a + " " + b);
    }
    public static void main(String[] args) {
        print();
        InstanceBlock i = new InstanceBlock();
        i.show();
        print();
    }
}
