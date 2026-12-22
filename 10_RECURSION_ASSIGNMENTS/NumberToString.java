public class NumberToString {
    // Array to map digits to words
    static String[] words = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

    public static void printDigits(int n) {
        // Base Case: If number becomes 0, stop recursion
        if (n == 0) {
            return;
        }

        // Recursive Step: Call the function for the rest of the number first
        // This ensures we print from left to right
        printDigits(n / 10);

        // Self Work: Get the last digit and print its word
        int lastDigit = n % 10;
        System.out.print(words[lastDigit] + " ");
    }

    public static void main(String[] args) {
        int input = 1947;
        
        if (input == 0) {
            System.out.println("zero");
        } else {
            printDigits(input);
        }
    }
}

// You're very welcome!

// It’s one of those "lightbulb moments" in programming when you realize that the order of lines in recursion is just as important as the logic itself.

// By placing the recursive call first, you essentially told the computer: "Don't speak yet; go find the beginning of the story first."