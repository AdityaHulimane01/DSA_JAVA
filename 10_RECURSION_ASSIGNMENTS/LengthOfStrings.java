public class LengthOfStrings {
    public static void FindLength(int n , String str){
        if(n == str.length()) {
            System.out.println("The length of the string is : " + n);  
            return;
        }
        FindLength(n+1, str);
    }

    public static void main(String[] args) {
        FindLength(0, new String("Aditya"));
    }
}
