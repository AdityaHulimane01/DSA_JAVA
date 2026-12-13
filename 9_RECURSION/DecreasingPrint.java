public class DecreasingPrint {
    public static void printDec(int n) {
        if (n < 1) return;           // defensive base case
        System.out.print(n + " ");
        printDec(n - 1);
    }

    public static void printInc(int n) {
        if (n < 1) return;           // defensive base case
        printInc(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        int n = 10;
        printDec(n);
        System.out.println();        // separate lines, prevents running together
        printInc(n);
        System.out.println();        // final newline
    }
}
