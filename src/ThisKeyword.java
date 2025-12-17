public class ThisKeyword {
    ThisKeyword() {
     this(3);
    }
    ThisKeyword(int a) {
        System.out.println(a);
    }
    public static void main(String[] args) {
        ThisKeyword tk = new ThisKeyword();
    }
}
