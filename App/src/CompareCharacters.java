public class CompareCharacters {
    public static void main(String[] args) {
        String str = "madam";

        // Convert string to char array
        char[] arr = str.toCharArray();

        int start = 0;
        int end = arr.length - 1;
        boolean isSame = true;

        while (start < end) {
            if (arr[start] != arr[end]) {
                isSame = false;
                break;
            }
            start++;
            end--;
        }

        if (isSame) {
            System.out.println("Characters match from start and end");
        } else {
            System.out.println("Characters do not match");
        }
    }
}

