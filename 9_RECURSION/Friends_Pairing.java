public class Friends_Pairing {
    public static int friendsPiring(int n){
        if( n == 1 || n == 2) return n;

        return friendsPiring(n-1) + ((n-1) * friendsPiring(n-2));
    }
    public static void main(String[] args) {
        System.out.println(friendsPiring(3));
    }
}
