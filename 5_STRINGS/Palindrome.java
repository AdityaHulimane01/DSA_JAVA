import java.util.Scanner;

public class Palindrome {
    public static boolean isPalindrome(String str){
        for(int i = 0 ; i < str.length()/2 ; i++){
            if(str.charAt(i) != str.charAt(str.length() - i - 1)){
                 System.out.println("The String is not Palindrome");
                 return false;
            }
        }
        System.out.println("The String is Palindrome");
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        isPalindrome(str);
        sc.close();
    }
}
