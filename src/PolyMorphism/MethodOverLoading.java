package PolyMorphism;

public class MethodOverLoading {
    int add() {
        int a=3,b=3,c;
         c = a+b;
         return c;

    }
    void add(int y) {
        int x=3;
       int c = x+y;
        System.out.println(c);
    }
    void add(double a, int b) {
        double c;
        c = a+b;
        System.out.println(c);
    }
    public static void main(String[] args) {
        MethodOverLoading mo = new MethodOverLoading();
        int returningShow = mo.add();
        System.out.println(returningShow);
        mo.add(6); mo.add(4.6,6);
    }
}
