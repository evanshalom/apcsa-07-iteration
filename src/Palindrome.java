public class Palindrome {
    public static void main(String[] args) {
        String word = "racecar";

        // Forwards
        for (int i = 0; i < word.length(); i++) {
            String ch = word.substring(i, i + 1);
            System.out.println(i + "=" + ch);
        }

        System.out.println("---backwards---");

        // Backwards
        String rev = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            String ch = word.substring(i, i + 1);
            rev = rev + ch;
            System.out.println(i + "=" + ch);
        }

        System.out.println("Reverse=" + rev);
        System.out.println("Palindrome=" + word.equals(rev));
    }
}
