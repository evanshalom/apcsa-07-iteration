import java.util.Scanner;

public class StatsCollector {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // declare count, sum, min, max
        int count = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int highScores = 0;

        System.out.print("What is the score? ");
        int score = in.nextInt();
        while (score != -1) {
            count++;
            sum += score;
            if (score < min) {
                min = score;
            }
            if (score > max) {
                max = score;
            }
            if (score >= 90) {
                highScores++;
            }

            System.out.print("What is the score? ");
            score = in.nextInt();
        }

        if (count == 0) {
            System.out.println("No scores were entered.");
        } else {
            System.out.println("Count: " + count);
            System.out.println("Sum: " + sum);
            System.out.println("Min: " + min);
            System.out.println("Max: " + max);
            System.out.println("Average: " + (double) sum / count);
            System.out.println("Scores of 90 or more: " + highScores);
            System.out.println("Percent of scores that are 90 or more: "
                    + (double) highScores / count * 100 + "%");
        }
    }
}
