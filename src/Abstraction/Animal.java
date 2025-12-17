package Abstraction;

public abstract class Animal {
    // we also write non abstract method in abstract class
    Animal() {
        System.out.println("All Animals....");
    }
    public abstract void sound();
}
class Dog extends Animal {
    Dog() {
        super();
    }
    public void sound() {
        System.out.println("Dog is Barking");
    }
}
class Tiger extends Animal {
    Tiger() {
        super();
    }
    public void sound() {
        System.out.println("Tiger is Roaring");
    }
}
class test {
    public static void main(String[] args) {
        Dog d = new Dog();
        Tiger t = new Tiger();
        d.sound(); t.sound();
    }
}
