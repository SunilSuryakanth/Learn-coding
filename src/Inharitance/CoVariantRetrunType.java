package Inharitance;

public class CoVariantRetrunType {
    public static void main(String[] args) {
        B b = new B();
        b.show();
    }
}
class A {
    A show() {
        System.out.println("super class method A");
        return this; // this --> new A();
    }
}
class B extends A {
    @Override
    B show() {
        super.show();
        System.out.println("Sub class method B ");
        return this; // this --> new B();
    }
}
