package PolyMorphism;

public class Encapsulation {
    private int value;

    public void setValue(int a) {
        value = a;
    }
    public int getValue() {
        return value;
    }
}
class testEncapsulation {
    public static void main(String[] args) {
        Encapsulation e = new Encapsulation();
        e.setValue(13);
        int val = e.getValue();
        System.out.println(val);
    }
}
