public class powToX {
    public static int finder(int x , int n){

        if(n == 1) return x;

        return x * finder(x, n - 1);
    }
    public static void main(String[] args) {
        int x = 2;
        System.out.print(finder(x, 10));
    }
}
