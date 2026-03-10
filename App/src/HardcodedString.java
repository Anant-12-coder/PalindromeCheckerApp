public class HardcodedString {

    public static void main(String[] args) {

        System.out.println("Welcome to the Palindrome Checker Application!");
        System.out.println("Version: 1.0");
        System.out.println("Developer: Anant");
        System.out.println();

        // Hardcoded string literal
        String word = "madam";

        String reversed = "";

        // Reverse the string
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Conditional statement to check palindrome
        if (word.equals(reversed)) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }

        System.out.println("Program exited.");
    }
}

