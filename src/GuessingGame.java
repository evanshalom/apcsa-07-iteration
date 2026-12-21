import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int secret = 7;
        int count = 0;
        int guess = 0;
        while (guess != secret) {
            System.out.println(guess);
            count  ++;
            System.out.println("Make a next guess: ");
            guess = in.nextInt();
        }

        System.out.println("Congrats, you guessed it in " + count + " tries");

        }
}
