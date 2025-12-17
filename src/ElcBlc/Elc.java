package ElcBlc;

public class Elc {
    public static void main(String[] args) {

        int s=3,x=3,rem;
        rem = s%x;
        System.out.println("Reminder is: " + rem);

        AmezonBlc obj = new AmezonBlc();
        obj.input();
        obj.show();
        System.out.println(obj.s);

        FlipkartBlc f = new FlipkartBlc();
        f.input();
        f.show();
    }
}
