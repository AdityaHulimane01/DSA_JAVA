public class Sum_of_natural_Numbers {
    public static int sum(int n) {
        if (n < 0)
            throw new IllegalArgumentException("Negative input not allowed");
        if (n == 0)
            return 0;

        return n + sum(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        int ans = sum(n);
        System.out.println(ans);

    }
}
