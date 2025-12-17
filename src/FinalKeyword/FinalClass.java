package FinalKeyword;

 //final
class FinalClass {
    int a = 5;
}
class testfinalClass extends FinalClass{  // here we get exeption
    public static void main(String[] args) {
        FinalClass f = new FinalClass();
        System.out.println(f.a);
    }
}
