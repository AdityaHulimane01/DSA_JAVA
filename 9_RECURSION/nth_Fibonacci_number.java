public class nth_Fibonacci_number {
    public static int fibo(int n){
        if(n == 0 || n == 1)  return n;
           
        int fibnm1 = fibo(n-1);
        int fibnm2 = fibo(n-2);
        int fiboNth = fibnm1 + fibnm2;
        return fiboNth;
    }
    public static void main(String[] args) {
        int n = 28;
        System.out.println(fibo(n));
    }
}
