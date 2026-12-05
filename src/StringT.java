public class StringT {

    public static void main(String[] args) {
        System.out.println("--- Practice 7 ---");
        System.out.println("Education -> " + countVowels("Education"));

        System.out.println("\n--- Practice 8 ---");
        System.out.println("Java2026! -> " + countDigits("Java2026!"));

        System.out.println("\n--- Practice 9 ---");
        System.out.println("Programming -> " + reverseWord("Programming"));

        System.out.println("\n--- Practice 10 ---");
        System.out.println("Level -> " + isPalindrome("Level"));
        System.out.println("Hello -> " + isPalindrome("Hello"));

        System.out.println("\n--- Practice 11 ---");
        System.out.println("Hello   world  Java -> " + countWords("Hello   world  Java"));

        System.out.println("\n--- Practice 12 ---");
        System.out.println("banana -> " + mostFrequentChar("banana"));

        System.out.println("\n--- Homework A ---");
        System.out.println("Password123 -> " + isValidPassword("Password123"));
        System.out.println("pass -> " + isValidPassword("pass"));

        System.out.println("\n--- Homework B ---");
        System.out.println("JAVA -> " + simpleEncoder("JAVA"));

        System.out.println("\n--- Homework C ---");
        characterFrequency("banana");
    }

     //7
    public static int countVowels(String text) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) count++;
        }
        return count;
    }

    //8
    public static int countDigits(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isDigit(text.charAt(i))) count++;
        }
        return count;
    }

    //9
    public static String reverseWord(String word) {
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        return reversed;
    }

     //10
    public static boolean isPalindrome(String word) {
        String lower = word.toLowerCase();
        String rev = "";
        for (int i = lower.length() - 1; i >= 0; i--) {
            rev += lower.charAt(i);
        }
        return lower.equals(rev);
    }

     //11
    public static int countWords(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return 0;
        return trimmed.split("\\s+").length;
    }

    //12
    public static char mostFrequentChar(String word) {
        int[] counts = new int[256];
        int maxCount = 0;
        char maxChar = ' ';
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            counts[c]++;
            if (counts[c] > maxCount) {
                maxCount = counts[c];
                maxChar = c;
            }
        }
        return maxChar;
    }

    //A
    public static boolean isValidPassword(String password) {
        if (password.length() < 8) return false;
        boolean hasUpper = false, hasLower = false, hasDigit = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
            if (Character.isDigit(c)) hasDigit = true;
        }
        return hasUpper && hasLower && hasDigit;
    }

    //B
    public static String simpleEncoder(String text) {
        String encoded = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                if (c == 'Z') encoded += 'A';
                else encoded += (char)(c + 1);
            } else {
                encoded += c;
            }
        }
        return encoded;
    }

    //C
    public static void characterFrequency(String text) {
        boolean[] printed = new boolean[256];
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!printed[c]) {
                int count = 0;
                for (int j = 0; j < text.length(); j++) {
                    if (text.charAt(j) == c) count++;
                }
                System.out.print(c + ":" + count + " ");
                printed[c] = true;
            }
        }
        System.out.println();
    }
}
