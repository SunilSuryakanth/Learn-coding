package PolyMorphism;

public class MethodOverriding {
    public static void main(String[] args) {
        shape s = new square();
        s.draw();
    }
}
class shape {
    void draw() {
        System.out.println("Can't say the shape type");
    }
}
class square extends shape{
    @Override
    void draw(){
        super.draw(); // this help to call super class method
        System.out.println("Square shape");
    }
}
