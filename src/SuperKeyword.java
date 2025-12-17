public class SuperKeyword {
    SuperKeyword() {
        System.out.println("HElLO Anju");
    }
    SuperKeyword(int a) {
        System.out.println(a);
    }
}
class subSuper extends SuperKeyword {
    subSuper() {
        //super(); this calls by default in constructor where no parameter in super class
        super(4);
        System.out.println("HELLO Sunil");
    }
    public static void main(String[] args) {
        subSuper sS = new subSuper();
    }
}
