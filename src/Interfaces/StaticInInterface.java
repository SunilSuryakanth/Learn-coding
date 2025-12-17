package Interfaces;

interface staticMethod {
    void disp();// public + abstract
    public static void change() {
        System.out.println("Is changable with @Override notation?");

    }
    public static void show() {
        System.out.println("Static method of interface cant overrice");
    }
}
class OverRideDisp implements staticMethod{
    @Override
    public void disp() {
        System.out.println("Overriding from interface");
    }
    // when not @Override notaion this is modificable
    public static void show() {
        System.out.println("Error!");
    }

    // @Override // this line gives exeption
    public static void change() {
        System.out.println("is this happen??");
    }
}
public class StaticInInterface {
    public static void main(String[] args) {
        OverRideDisp o = new OverRideDisp();
        o.disp(); o.show();
        o.change(); // this gives error
        staticMethod.show();
    }

}
