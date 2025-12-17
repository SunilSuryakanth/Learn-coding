package FinalKeyword;

public class FinalMethod {
    void MobileNum() {
        System.out.println("7993107981");
    }
    final void AccountPin() {
        System.out.println("9088");
    }
}
class test extends FinalMethod{
//    public void AccountPin() {
//        System.out.println("Not changable coz final ");
//    }
    public static void main(String[] args) {

        test t = new test();
        t.MobileNum();
        t.AccountPin();
    }
}

