package Constructor;

public class Constrctr {

    int a; String s;
    Constrctr() {
        a=0; s =null;
    }
    void show() {
        System.out.println(a + " " + s);
    }
}
class check {
    public static void main(String[] args) {
        Constrctr c = new Constrctr();
        c.show();
    }
}
