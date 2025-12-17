package Interfaces;

public class Multiple implements A,B {
    public void show() {
        System.out.println("interface A & b");
    }
    public static void main(String[] args) {
        Multiple m = new Multiple();
        m.show();
    }
}
interface A {
    void show();
}
interface B {
    void show();
}

