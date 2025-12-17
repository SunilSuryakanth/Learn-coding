package Inharitance;

public class OverrideAnnotation {
    void show() {
        System.out.println("Super class show method ");
    }
}
class testOverride extends OverrideAnnotation {
    @Override
    void show() {
        super.show();
        System.out.println("Sub class show method");
    }
    //@Override // this gives error when we write override
    void check() {
        System.out.println("Sub class check method");
    }
    public static void main(String[] args) {
        testOverride t = new testOverride();
        t.show(); t.check();
    }
}
