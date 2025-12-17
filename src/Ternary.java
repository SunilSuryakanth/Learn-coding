public class Ternary {
    public static void main(String[] args) {
        // Ternary operators small code then the ifelse but this is more complex then that
        
        int a = 10; int b = 20; int c = 55; int max;
        max = (a>b) ? (a>c ? a : c) : (b>c ? b : c);
        System.out.println(max);
    }
}
