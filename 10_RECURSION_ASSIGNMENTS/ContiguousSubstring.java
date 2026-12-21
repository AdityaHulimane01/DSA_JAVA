public class ContiguousSubstring {
    
    public static int countSubstrings(String str, int i, int j, int n) {
        // Base Case: If there's only 1 character, it's a valid substring
        if (n == 1) {
            return 1;
        }
        // Base Case: If length is less than or equal to 0
        if (n <= 0) {
            return 0;
        }

        // Recursive logic:
        // Count in (start+1 to end) + Count in (start to end-1) - Count in (start+1 to end-1)
        int res = countSubstrings(str, i + 1, j, n - 1) + 
                  countSubstrings(str, i, j - 1, n - 1) - 
                  countSubstrings(str, i + 1, j - 1, n - 2);

        // If the first and last characters of the current substring match, add 1
        if (str.charAt(i) == str.charAt(j)) {
            res++;
        }

        return res;
    }

    public static void main(String[] args) {
        String str = "abcab";
        int n = str.length();
        System.out.println("Total count: " + countSubstrings(str, 0, n - 1, n));
    }
}