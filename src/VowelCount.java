public class VowelCount {
    public static void main(String[] args) {
        String text = "Queue Is Awesome";
        // Count the vowels. Hint: a letter is a vowel if "aeiouAEIOU".indexOf(letter) >= 0
        String vowels = "aeiouAEIOU";
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            String letter = text.substring(i, i + 1);
            if (vowels.indexOf(letter) >= 0) {
                count++;
            }
        }
        System.out.println("There are " + count + " vowels in this text.");
}
