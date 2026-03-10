public class ReverseString {

    public static void main(String[] args) {

        System.out.println("Palindrome Checker Application");
        System.out.println("Version: 1.0");
        System.out.println("Developer: Anant");
        System.out.println();

        // Original string
        String original = "level";

        // Variable to store reversed string
        String reversed = "";

        // Reverse the string using for loop
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }

        // Compare original and reversed string
        if (original.equals(reversed)) {
            System.out.println("The string \"" + original + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + original + "\" is NOT a Palindrome.");
        }

        System.out.println("Program Ended.");
    }
}

