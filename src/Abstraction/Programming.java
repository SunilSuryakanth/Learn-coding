package Abstraction;

public abstract class Programming {
    public abstract void developer();
    public abstract void rank();
}
abstract class HTML extends Programming {
    @Override
    public void developer() {
        System.out.println("Tim Berners lee");
    }
}
class JAVA extends HTML {
    public void rank() {
        System.out.println("2nd rank");
    }
    public void developer() {
        super.developer();
        System.out.println("James Gosling");
    }
}
class main {
    public static void main(String[] args) {
        JAVA j = new JAVA();
        j.developer(); j.rank();
    }
}
