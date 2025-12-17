public class Methods {
    static void add(int a,int b) {
       // int a=10,b=20;
        System.out.println(a+b);
    }
    void display() { // for readability
        System.out.println("I Love you anju");
    }
    public static void main(String[] args) {
        Methods obj = new Methods();
        obj.display();
        obj.display(); // decrease line of code and repeatation
        Methods.add(3,4);
        //add(); //same output
    }
}
