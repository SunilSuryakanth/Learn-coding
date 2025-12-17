package NewKeyword;

public class InstanceAndStatic {
    int a = 3;

    public static void main(String[] args) {
        // System.out.println(a); // this is not possible
        InstanceAndStatic i = new InstanceAndStatic();
        System.out.println(i.a);
    }
}
