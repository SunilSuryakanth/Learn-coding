public class Loops {
    static void printDoWhile() {
        int n = 1;
        do {
            System.out.println("AS Forever");
            n++;
        } while (n <= 5);
    }

    static void printWhileLoop() {
        int n = 1;
        while (n <= 5) {
            System.out.println("As ");
            n++;
        }
    }

    static void printForLoop() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Miss you ma");
        }
    }

    static void forEachLoop() {
        int arr[] = {3, 5, 34, 53, 53, 5, 5};
        for (int a : arr) {
            System.out.print(a + " ");
        }
    }

    static void printWithForArray() {
        int arr[] = {3, 52, 53, 5, 6, 8};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        printWhileLoop();
        System.out.println();
        printDoWhile();
        System.out.println();
        printForLoop();
        forEachLoop();
        System.out.println();
        printWithForArray();
    }
}