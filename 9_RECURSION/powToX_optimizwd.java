public class powToX_optimizwd {
    public static int powerFinder(int x , int n){
       if(n == 1)  return x;

       int halfPower= powerFinder(x, n/2);
       int halfPowersq = halfPower * halfPower;

       if(n % 2 != 0){
        halfPowersq = x * halfPowersq;
       }

       return halfPowersq;

    }
    public static void main(String[] args) {
        int x = 2;
        System.out.println(powerFinder(x, 5));
    }
}
