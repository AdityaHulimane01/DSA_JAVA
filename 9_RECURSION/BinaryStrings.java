public class BinaryStrings {
    public static void printBinaryStrings(int n , int lastPlace , String str){
       if( n == 0 ) {
        System.out.println(str);
        return;
       }

       printBinaryStrings(n-1, 1, str+"1");
       if(lastPlace == 1){
         printBinaryStrings(n-1, 0, str+"0");
       }
    } 
public static void main(String[] args) {
    printBinaryStrings(3, 1, new String(""));
   } 
}
 

// no consective 0 will be placed for the n places in binary string