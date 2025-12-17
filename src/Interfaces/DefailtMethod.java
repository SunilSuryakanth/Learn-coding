package Interfaces;
interface X {
    void x1(); // public + abstract
    void x2(); // public + abstract
    default void x3() { // default + not abstract
        System.out.println("May or may not in implimenting classes");
    }
}
class Y implements X {
    public void x1() {
        System.out.println("Class Y x1()");
    }
    public void x2() {
        System.out.println("Class Y x2()");
    }
    public void x3() {
        System.out.println("Class y implemented x3() method ");
    }
}
class Z implements X {
    public void x1() {
        System.out.println("Class Z x1()");
    }
    public void x2() {
        System.out.println("Class Z x2()");
    }
}
public class DefailtMethod {
    public static void main(String[] args) {
        Y y = new Y();
        Z z = new Z();
        y.x1(); y.x2(); y.x3(); // this calls Y class own method
        z.x1(); z.x2(); z.x3(); // this calls default from interface
    }
}
