package Constructor;

public class CopyC {
    int a; String b;
    CopyC() {
        a = 55; b = "anju";
        System.out.println(a + " " + b);
    }
    CopyC(CopyC ref) {
        a=ref.a;
        b = ref.b;
        System.out.println(a + " " + b);
    }
}
class Check1 {
    public static void main(String[] args) {
        CopyC c = new CopyC();
        CopyC ref= new CopyC(c);

    }
}
